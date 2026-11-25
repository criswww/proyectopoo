package com.poo.sistema;

public abstract class persona {
    private String nombre;
    private int rut;

    public persona(String nombre, int rut){
        this.nombre=nombre;
        this.rut=rut;
    }

    public String getNombre(){
        return nombre;
    }

    public int getRut(){
        return rut;
    }
    
}
