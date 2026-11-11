package ec.edu.uce.pa.paquete.extensiones;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

@ApplicationScoped
@Named("dron")
public class TransporteExtensionDron implements TransporteExtension {
    @Override
    public void emitirGuia(String destino, double peso) {
        System.out.println(
                "Guía de transporte por DRON generada para paquete con destino: " + destino + " y peso : " + peso
                        + " kg");
    }
}
