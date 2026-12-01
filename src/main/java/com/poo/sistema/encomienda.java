package com.poo.sistema;
//integrantes: crisutobal cisterna y enzo paulone

public class encomienda {
    private vuelo vuelo;
    private cliente cliente;
    private int kg;
    private int precioEnc;

    public encomienda(vuelo vuelo, cliente cliente, int kg){
        this.vuelo=vuelo;
        this.cliente=cliente;
        this.kg=kg;
    }

    public vuelo getVuelo(){
        return vuelo;
    }

    public cliente getCliente(){
        return cliente;
    }

    public int getKg(){
        return kg;
    }

    public int getPrecioEnc(){
        return precioEnc;
    }

    public int calcularPrecio(){
        precioEnc=kg*vuelo.getDestino().getPrecioKg();
        return precioEnc;
    }

    public boolean confirmar(){
        return vuelo.agregarCarga(kg);
    }
}
