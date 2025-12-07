package processors;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;

public class ValidacaoProcessor implements Processor {

    @Override
    public void process(Exchange exchange) throws Exception {

        String body = exchange.getIn().getBody(String.class);

        // Validação simples
        if (!body.contains("id")) {
            throw new Exception("Arquivo inválido: campo 'id' não encontrado.");
        }

        if (!body.contains("valor")) {
            throw new Exception("Arquivo inválido: campo 'valor' não encontrado.");
        }

        // tudo ok
    }
}
