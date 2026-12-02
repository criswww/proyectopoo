package com.poo.sistema;
//integrantes cristobal cisterna y enzo paulone

public class descuentos {

    public static double calcular(cliente cliente, double descGerente, boolean esPasaje){
        double d=0;
        if (cliente.descuento()){
            d=10;
        }
        if (esPasaje){
            if (cliente.isEmergencia()){
                d=100;
            }
        }
        if (descGerente>d){
            d=descGerente;
        }
        if (d>100){
            d=100;
        }
        return d;
    }

    public static int cotizarPasaje(vuelo vuelo, cliente cliente, double descGerente){
        int precio=vuelo.getDestino().getPrecio();
        double d=calcular(cliente, descGerente, true);
        return (int)(precio-precio*d/100);
    }

    public static int cotizarEncomienda(vuelo vuelo, cliente cliente, int kg, double descGerente){
        int precio=kg*vuelo.getDestino().getPrecioKg();
        double d=calcular(cliente, descGerente, false);
        return (int)(precio-precio*d/100);
    }
}