package ec.edu.uce.pa.paquete.interceptores;

import ec.edu.uce.pa.paquete.Envio;
import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@VerificarEnvioExtranjero
@Interceptor
@Priority(Interceptor.Priority.APPLICATION+1)
public class VerificarEnvioExtranjeroInterceptor {

    @AroundInvoke
    public Object interceptar(InvocationContext context) throws Exception {
        Object[] valores = context.getParameters();
        Envio envio = (Envio) valores[0];
        if (envio.isEsInternacional() == true) {
            double nuevoPeso = envio.getPesoKg() * 1.20;
            System.out.println("El envio es internacional - Peso total con recargo es de " + nuevoPeso + "kg");
            envio.setPesoKg(nuevoPeso);
        }
        return context.proceed();
    }
}
