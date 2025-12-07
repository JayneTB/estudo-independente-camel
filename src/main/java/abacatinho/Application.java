package abacatinho;

import org.apache.camel.main.Main;
import routes.PedidoRoute;

public class Application {

    public static void main(String[] args) throws Exception {

        Main main = new Main();
        main.configure().addRoutesBuilder(new PedidoRoute());

        System.out.println("=== Apache Camel iniciado ===");
        System.out.println("Aguardando arquivos em /data/in...");
        main.run();
    }
}
