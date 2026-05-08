package com.api.eu1;

public class Transaccion {

    private String id;
    private double monto;

    public Transaccion() {

    }

    public Transaccion(String id, double monto) {
        this.id = id;
        this.monto = monto;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

}
