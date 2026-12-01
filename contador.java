package com.poo.sistema;

public class contador {
    private int pasajes;
    private int encomiendas;
    private int vuelos;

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
