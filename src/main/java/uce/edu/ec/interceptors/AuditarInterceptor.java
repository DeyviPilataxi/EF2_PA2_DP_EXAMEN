package uce.edu.ec.interceptors;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Auditar
@Interceptor
public class AuditarInterceptor {

     @AroundInvoke 
    public Object medir(InvocationContext context) throws Exception {

        System.out.println("se ejecuto antes del metodo");
        System.out.println("metodo interceptado: " + context.getMethod().getName());

        long inicio = System.currentTimeMillis();

        Object resultado = context.proceed();

        long fin = System.currentTimeMillis();

        long tiempoTranscurrido = fin - inicio;
        System.err.println("Tiempo transcurrido: " + tiempoTranscurrido);

        return resultado;
        

    }


}
