package ec.edu.uce.pa.paquete.extensiones;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped 
public class TransporteExtensionCamion implements TransporteExtension {
@Override
    public void emitirGuia(String destino, double peso) {
        System.out.println(
            "Guía de transporte por CAMION generada para paquete con destino: " + destino + " y peso : " + peso + " kg");
     }
}
