package com.api.eu1;

import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

@Dependent
public class ProcesarTransaccion {

    @Inject
    private BancoCentral bc;

    @ControlFraude
    public void ejecutar(Transaccion t) {

        System.out.println("procesando transaccion" 
        + t.getId() + "por el monto de " + t.getMonto());
        bc.restarFondos(t.getMonto());

    }

}
