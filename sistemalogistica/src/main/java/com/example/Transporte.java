package com.example;

public class Transporte {

    private String idTransporte;
    private double combustible;
    private double capacidadCarga;

    public Transporte(String idTransporte, double combustible, double capacidadCarga) {
        this.idTransporte = idTransporte;
        setCombustible(combustible);
        setCapacidadCarga(capacidadCarga);
    }

    public String getIdTransporte() {
        return idTransporte;
    }

    public double getCombustible() {
        return combustible;
    }

    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCombustible(double combustible) {

        if (combustible < 0) {
            this.combustible = 0;
        } else if (combustible > 100) {
            this.combustible = 100;
        } else {
            this.combustible = combustible;
        }
    }

    public void setCapacidadCarga(double capacidadCarga) {

        if (capacidadCarga < 0) {
            System.out.println("Error: capacidad inválida");
        } else {
            this.capacidadCarga = capacidadCarga;
        }
    }

    public void viajar(int distancia) {

        double gasto = distancia / 10.0;

        setCombustible(getCombustible() - gasto);
    }

    public void mostrarDatos() {

        System.out.println("ID: " + idTransporte);
        System.out.println("Combustible: " + combustible);
        System.out.println("Capacidad: " + capacidadCarga);
    }
}