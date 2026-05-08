package com.api.eu1;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@ControlFraude
@Interceptor

public class ControlFraudeInterceptor {

    @AroundInvoke

    public Object revisar(InvocationContext context) throws Exception {

        Object[] parametros = context.getParameters();
        Transaccion transaccion = null;

        for (Object param : parametros)

        {
            if (param instanceof Transaccion) {

                transaccion = (Transaccion) param;
                break;
            }

        }
        if (transaccion != null && transaccion.getMonto() > 10000.0) {

            throw new SecurityException("bloqueada por exceder el monto");

        }
        return context.proceed();
    }

}
