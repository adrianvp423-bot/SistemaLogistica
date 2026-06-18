package com.example;

public class CamionDeReparto extends Transporte {

    private boolean tieneRefrigeracion;

    public CamionDeReparto(String idTransporte, double combustible,
                            double capacidadCarga, boolean tieneRefrigeracion) {

        super(idTransporte, combustible, capacidadCarga);
        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    @Override
    public void viajar(int distancia) {

        double gasto = distancia / 10.0;

        if (tieneRefrigeracion) {
            gasto = gasto * 2;
        }

        setCombustible(getCombustible() - gasto);
    }

    @Override
    public void mostrarDatos() {

        super.mostrarDatos();

        System.out.println("Refrigeración: " + tieneRefrigeracion);
    }
}