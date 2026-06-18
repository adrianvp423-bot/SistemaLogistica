package com.example;

public class BuqueCarga extends Transporte {

    private int cantidadContenedores;

    public BuqueCarga(String idTransporte,
                      double combustible,
                      double capacidadCarga,
                      int cantidadContenedores) {

        super(
                idTransporte,
                combustible,
                capacidadCarga
        );

        this.cantidadContenedores =
                cantidadContenedores;
    }

    public void atracarEnPuerto() {

        System.out.println(
                "El buque "
                        + getIdTransporte()
                        + " está listo para descarga."
        );
    }

    @Override
    public void mostrarDatos() {

        super.mostrarDatos();

        System.out.println(
                "Contenedores: "
                        + cantidadContenedores
        );

        double costoViaje =
                cantidadContenedores * 100;

        System.out.println(
                "Costo de viaje: USD "
                        + costoViaje
        );
    }
}