package com.poo.sistema;
//integrantes cristobal cisterna y enzo paulone

public class cliente extends persona{
    private int cantVuelos;
    private boolean emergencia;

    public cliente(String nombre, String rut, int cantVuelos, boolean emergencia){
        super(nombre,rut);
        this.cantVuelos=cantVuelos;
        this.emergencia=emergencia;
    }
    
    public int getCantVuelos(){
        return cantVuelos;
    }

    public void setCantVuelos(int cantVuelos){
        this.cantVuelos=cantVuelos;
    }

    public void restarVuelo(){
        if (cantVuelos>0){ //al cancelar devuelvo el vuelo que se habia sumado
            cantVuelos--;
        }
    }

    public boolean isEmergencia(){
        return emergencia;
    }

    public void setEmergencia(boolean emergencia){
        this.emergencia=emergencia;
    }

    public void sumarVuelo(){ //suma la cantidad de vuelos del cliente para poder aplicar en un futuro el descuento por vuelos>10
        cantVuelos++;
    } 

    public boolean descuento(){
        if (cantVuelos>10){
            return true;
        }
        return false;        
    }
}
