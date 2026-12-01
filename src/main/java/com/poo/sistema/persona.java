package com.poo.sistema;

public abstract class persona {
    private String nombre;
    private String rut;

    public persona(String nombre, String rut){
        this.nombre=nombre;
        this.rut=rut;
    }

    public String getNombre(){
        return nombre;
    }

    public String getRut(){
        return rut;
    }
    
}
