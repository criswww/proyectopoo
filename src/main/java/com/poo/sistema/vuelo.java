package com.poo.sistema;
//integrantes cristobal cisterna y enzo paulone

import java.time.LocalDate;
import java.time.LocalTime;

public class vuelo {
    private destino destino;
    private avion avion;
    private LocalDate fecha;
    private LocalTime hora;
    private boolean extraordinario; 
    private asiento[] asientos;
    private int carga;
    private int asientosLibres; //este atributo lo hago para usarlo en el metodo de una manera mas facil

    public vuelo(destino destino, avion avion, LocalDate fecha, LocalTime hora, boolean extraordinario){
        this.destino=destino;
        this.avion=avion;
        this.fecha=fecha;
        this.hora=hora;
        this.extraordinario=extraordinario;
        this.carga=0;
        this.asientosLibres=avion.getCapacidad();// la cantidad de asientos depende del avion de referencia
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

    public LocalDate getFecha(){
        return fecha;
    }

    public LocalTime getHora(){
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

    //metodos (escribo esto para saber que de aqui en adelante estan los metodos
    //         en caso de querer cambiar algo dentro)

    public int asientosDisp(){
        return asientosLibres;
    }

    public int cargaDisp(){
        return avion.getCapacidadKg()-carga;
    }

    public boolean agregarCarga(int kg){
        if (kg<0-carga){ //al cancelar no puedo sacar mas kilos de los que tiene el avion
            return false;
        }
        if  (kg<=cargaDisp()){
            carga+=kg;
            return true;
        }
        return false;
    }

    public boolean reservarAsiento(asiento asiento){
        if (!tieneAsiento(asiento)){
            return false;
        }
        if(asiento.isDisp()){//consulta si el asiento en si esta disponiible
            asiento.ocupado();//lo reserva dejandolo como ocupado
            asientosLibres--; //descuenta alcontador de asientos libres
            return true; //termina de consfirmar la reserva del asiento
        }
        return false;
    }

    public void cancelarAsiento(asiento asiento){
        if (!tieneAsiento(asiento)){
            return;
        }
        if (!asiento.isDisp()){ //como el metodo de consulta era isDisp se usa ! para referirse al caso contrario
            asiento.libre(); //lo libera marcandolo como libre
            asientosLibres++; //lo agrega al contador
        }
    }

    private boolean tieneAsiento(asiento asiento){
        for (asiento a:asientos){
            if (a==asiento){ //comparo el asiento mismo pq otro avion puede tener el mismo numero
                return true;
            }
        }
        return false;
    }
}
