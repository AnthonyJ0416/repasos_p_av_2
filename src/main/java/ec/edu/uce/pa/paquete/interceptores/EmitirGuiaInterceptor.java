package ec.edu.uce.pa.paquete.interceptores;

import ec.edu.uce.pa.paquete.Envio;
import ec.edu.uce.pa.paquete.extensiones.TransporteExtension;
import ec.edu.uce.pa.paquete.extensiones.TransporteExtensionDron;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@EmitirGuia
@Interceptor
@Priority(Interceptor.Priority.APPLICATION + 3)
public class EmitirGuiaInterceptor {

    
    
    private TransporteExtension transporteExtension;
    @Inject 
    public void setTransporteExtension(@Named("dron")TransporteExtension transporteExtension) {
        this.transporteExtension = transporteExtension;
    }

    @AroundInvoke 
    public Object interceptar(InvocationContext context) throws Exception {
        Object resultado = context.proceed();

        Object[] valores = context.getParameters();
        Envio envio = (Envio) valores[0];
        this.transporteExtension.emitirGuia(envio.getDestino(), envio.getPesoKg());

        return resultado;
    }

}
