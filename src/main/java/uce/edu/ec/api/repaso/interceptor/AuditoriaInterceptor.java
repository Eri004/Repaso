package uce.edu.ec.api.repaso.interceptor;

import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Auditoria
@Priority(0)
public class AuditoriaInterceptor {
    
    @Inject
    ContadorGlobal contadorGlobal;

    @AroundInvoke
    public Object auditarOperacion(InvocationContext context) throws Exception {
        String metodo = context.getMethod().getName();

        if ("prestarLibro".equals(metodo)) {
            System.out.println("Auditoria: Metodo prestarLibro invocado");
            contadorGlobal.incrementarPrestamos();
        } else if ("devolverLibro".equals(metodo)) {
            System.out.println("Auditoria: Metodo devolverLibro invocado");
            contadorGlobal.incrementarDevoluciones();
        }

        return context.proceed();
    }

}
