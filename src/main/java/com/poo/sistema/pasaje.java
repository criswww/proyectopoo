package com.poo.sistema;
//integrantes cristobal cisterna y enzo paulone

public class pasaje {
    private venta venta; //la guardo aca pa encontrarla si se cancela
    private vuelo vuelo;
    private cliente cliente;
    private asiento asiento;
    private int precioAsiento;

    public pasaje(vuelo vuelo, cliente cliente, asiento asiento){
        this.vuelo=vuelo;
        this.cliente=cliente;
        this.asiento=asiento;
    }

    public vuelo getVuelo(){
        return vuelo;
    }

    public cliente getCliente(){
        return cliente;
    }

    public venta getVenta(){
        return venta;
    }

    public void setVenta(venta venta){
        this.venta=venta;
    }

    public asiento getAsiento(){
        return asiento;
    }

    public int getPrecioAsiento(){
        return precioAsiento;
    }

    public int calcularPrecio(){
        precioAsiento=vuelo.getDestino().getPrecio();
        return precioAsiento;
    }

    public boolean confirmar(){
        return vuelo.reservarAsiento(asiento);
    }

}
