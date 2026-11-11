package ec.edu.uce.pa.paquete.interceptores;

import ec.edu.uce.pa.paquete.AuditoriaAduana;
import ec.edu.uce.pa.paquete.Envio;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Aduana
@Interceptor
@Priority(Interceptor.Priority.APPLICATION+2)
public class AduanaInterceptor {

    @Inject
    private AuditoriaAduana auditoria;

    @AroundInvoke
    public Object interceptar(InvocationContext context) throws Exception {
        Object resultado = context.proceed();

        Object valores[] = context.getParameters();
        Envio envio = (Envio) valores[0];

        this.auditoria.registrarPaquete(envio.getCodigoRastreo(), envio.getPesoKg());
        return resultado;
    }
}
