package com.poo.sistema;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
 //integrantes: cristobal cisterna y enzo paulone
public class vuelo {
    private destino destino;
    private avion avion;
    private LocalDate fecha;
    private LocalTime hora;
    private boolean extraordinario; 
    private asiento[] asientos;
    private int carga;
    private int asientosLibres; //este atributo lo hago para usarlo en el metodo de una manera mas facil

    public vuelo(destino destino, avion avion, LocalDateTime fecha, LocalDateTime hora, boolean extraordinario, int carga, int asientosLibres){
        this.destino=destino;
        this.avion=avion;
        this.fecha=fecha;
        this.hora=hora;
        this.extraordinario=extraordinario;
        this.carga=carga;
        this.asientosLibres=avion.getCapacidad();// lo mismo, es para el metodo
        this.asientos= new asiento[avion.getCapacidad()];
        for (int i=0; i<asientos.length; i++){ //creo la lista aqui dentro porque dependiendo del avion es necesario cambiar la cantidad de asientos
            asientos[i]=new asiento(i+1);
        }
    }

    public destino getDestino(){
        return destino;
    }

    public avion getAvion(){
        return avion;
    }

    public LocalDateTime getFecha(){
        return fecha;
    }

    public LocalDateTime getHora(){
        return hora;
    }

    public boolean isExtraordinario(){
        return extraordinario;
    }

    public asiento[] getAsientos(){
        return asientos;
    }

    public double getCarga(){
        return carga;
    }

    public void setFecha(LocalDate fecha){
        this.fecha=fecha;
    }

    public void setHora(LocalTime hora){
        this.hora=hora;
    }

    //metodos

    public int asientosDisp(){
        return asientosLibres;
    }

    public int cargaDisp(){
        return avion.getCapacidadKg()-carga;
    }

    public boolean agregarCarga(int kg){
        if  (kg<=cargaDisp()){
            carga+=kg;
            return true;
        }
        return false;
    }
}
