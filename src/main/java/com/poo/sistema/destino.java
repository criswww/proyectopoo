package com.poo.sistema;
//integrante: Cristobal Cisterna y Enzo Paulone

public class destino{
    private String nombre;
    private int precio; //precio por persona  solamente
    private int precioKg;

    public destino(String nombre, int precio, int precioKg){
        this.nombre=nombre;
        this.precio=precio;
        this.precioKg=precioKg;
    }

    public String getNombre(){
        return nombre;
    }

    public int getPrecio(){
        return precio;
    }

    public int getPrecioKg(){
        return precioKg;
    }

    public void setNombre(String nombre){
        this.nombre=nombre;
    }

    public void setPrecio(int precio){
        this.precio=precio;
    }

    public void setPrecioKg(int precioKg){
        this.precioKg=precioKg;
    }
}