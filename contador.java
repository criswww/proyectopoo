package com.poo.sistema;

// Lleva la cantidad total de pasajes, encomiendas y vuelos 
public class contador {
    private int pasajes;
    private int encomiendas;
    private int vuelos;

    // Todos los contadores parten en 0
    public contador(){
        this.pasajes=0;
        this.encomiendas=0;
        this.vuelos=0;
    }

    
    public int getPasajes(){
        return pasajes;
    }

    public int getEncomiendas(){
        return encomiendas;
    }

    public int getVuelos(){
        return vuelos;
    }

    // Suman 1 al contador correspondiente
    public void sumarPasaje(){
        pasajes++;
    }

    public void sumarEncomienda(){
        encomiendas++;
    }

    public void sumarVuelo(){
        vuelos++;
    }
}
