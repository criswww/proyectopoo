package com.poo.sistema;

public class pasaje {
    private vuelo vuelo;
    private cliente cliente;
    private asiento asiento;
    private int precioAsiento;

    public pasaje(vuelo vuelo, cliente cliente, asiento asiento, int precioAsiento){
        this.vuelo=vuelo;
        this.cliente=cliente;
        this.asiento=asiento;
        this.precioAsiento=precioAsiento;
    }

    public vuelo getVuelo(){
        return vuelo;
    }

    public cliente getCliente(){
        return cliente;
    }

    public asiento getAsiento(){
        return asiento;
    }

    public int getPrecioAsiento(){
        return precioAsiento;
    }

    public int calcularPrecio(){
        precio=vuelo.getDestino().getPrecio();
        return precio;
    }

    public boolean confirmar(){
        return vuelo.reserva(asiento.getNum());
    }

    public boolean reservarAsiento(asiento asiento){
        if(asiento.isDisp()){
            asiento.ocupado();
            asientosLibres--;
            return true;
        }
        return false;
    }

    public void cancelarAsiento(asiento asiento){
        if (!asiento.isDisp()){
            asiento.libre();
            asientosLibres++;
        }
    }
}
