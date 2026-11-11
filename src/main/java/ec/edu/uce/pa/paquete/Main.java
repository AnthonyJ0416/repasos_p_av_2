package ec.edu.uce.pa.paquete;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {
  
    private EnvioService envioService;

      @Inject 
    public Main(EnvioService envioService) {
        this.envioService = envioService;
    }

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Iniciando app de logisitica envios ");
        Envio envio = new Envio("111112", 100, true, "Cabo Verde");
        this.envioService.despacharPaquete(envio);
        return 0;
    }

}
