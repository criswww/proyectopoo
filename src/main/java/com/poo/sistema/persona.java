package com.poo.sistema;
//integrantes cristobal cisterna y enzo paulone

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

    public void setNombre(String nombre){
        this.nombre=nombre; //asi puedo cambiar el nombre sin armar otra persona
    }

    public String getRut(){
        return rut;
    }
    
}
