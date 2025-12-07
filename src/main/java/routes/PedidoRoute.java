package routes;

import org.apache.camel.builder.RouteBuilder;
import processors.ValidacaoProcessor;
import processors.TransformacaoProcessor;
import org.apache.camel.model.rest.RestBindingMode;

public class PedidoRoute extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        // Tratamento de erros
        onException(Exception.class)
            .handled(true)
            .log("ERRO ao processar arquivo: ${exception.message}")
            .to("file:./data/error");

        // Configuração do REST com Jetty
        restConfiguration()
            .component("jetty")
            .host("0.0.0.0")
            .port(8080)
            .bindingMode(RestBindingMode.auto);

        // Endpoint REST interno
        rest("/pedidos")
            .post()
                .consumes("application/json")
                .produces("application/json")
                .to("direct:recebePedido");

        // Rota que recebe o pedido do REST
        from("direct:recebePedido")
            .routeId("endpoint-rest")
            .log("REST recebeu pedido: ${body}")
            .setBody(simple("{\"status\":\"recebido\"}"));

        // Rota de processamento de arquivos
        from("file:./data/in?noop=false&charset=utf-8")
            .routeId("processa-pedidos")
            .log("Lendo arquivo: ${header.CamelFileName}")
            .process(new ValidacaoProcessor())
            .process(new TransformacaoProcessor())
            .log("Enviando pedido ao endpoint REST...")
            .to("rest:post:pedidos")
            .log("Pedido enviado com sucesso!")
            .to("file:./data/processed");
    }
}
