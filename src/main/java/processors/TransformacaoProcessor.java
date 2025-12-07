package processors;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;

import java.time.LocalDateTime;
import java.util.Map;

public class TransformacaoProcessor implements Processor {

    @Override
    public void process(Exchange exchange) throws Exception {

        String body = exchange.getIn().getBody(String.class);

        ObjectMapper mapper = new ObjectMapper();
        Map<String, Object> pedido = mapper.readValue(
        body,
        new com.fasterxml.jackson.core.type.TypeReference<Map<String, Object>>() {}
);


        // adicionar campo
        pedido.put("processadoEm", LocalDateTime.now().toString());

        // substituir no Exchange
        exchange.getIn().setBody(pedido);
    }
}
