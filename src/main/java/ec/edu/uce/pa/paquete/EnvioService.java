package ec.edu.uce.pa.paquete;

import ec.edu.uce.pa.paquete.interceptores.Aduana;
import ec.edu.uce.pa.paquete.interceptores.EmitirGuia;
import ec.edu.uce.pa.paquete.interceptores.VerificarEnvioExtranjero;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EnvioService {
    @VerificarEnvioExtranjero
    @EmitirGuia
    @Aduana
    public String despacharPaquete(Envio envio) {
        System.out.println("Generando autorizacion y orden de envio del paquete:");
        System.out.println(envio.toString());
        return "Guia emitida con exito";
    }
}
