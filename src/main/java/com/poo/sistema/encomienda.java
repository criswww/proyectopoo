package com.poo.sistema;

public class encomienda {
    private vuelo vuelo;
    private cliente cliente;
    private int kg;
    precio int precioEnc;

    public encomienda(vuelo vuelo, cliente cliente, int kg){
        this.vuelo=vuelo;
        this.cliente=cliente;
        this.kg=kg;
        calcularPrecio();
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

    public int getPrecio(){
        return precio;
    }

    public int calcularPrecio(){
        precio=(int)(kg*vuelo.getDestino().getPrecioEnc());
        return precio;
    }

    public boolean confirmar(){
        return vuelo.agregarCarga(kg);
    }
}
