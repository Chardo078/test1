package com.api.eu1;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class BancoCentral {

private double reservaSaldo=100000.00;

public void restarFondos (double cantidad){

this.reservaSaldo -= cantidad;

System.out.println( "SALDO RESTANTE EN EL BANCO:  "+this.reservaSaldo);



}

public double getReservaSaldo(){

return reservaSaldo;
}
}
