package com.poo.sistema;
//integrante: Cristobal Cisterna y Enzo Paulone

public class avion {
    private String modelo;
    private int capacidad; //esta se refiere solamente a la capacidad de pasajeros
    private int capacidadKg;

    public avion(String modelo, int capacidad, int capacidadKg){
        this.modelo=modelo;
        this.capacidad=capacidad;
        this.capacidadKg=capacidadKg;
    }

    public String getModelo(){
        return modelo;
    }

    public int getCapacidad(){
        return capacidad;
    }

    public int getCapacidadKg(){
        return capacidadKg;
    }
}
