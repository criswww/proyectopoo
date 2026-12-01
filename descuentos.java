package com.poo.sistema;

// Calcula los descuentos y cotiza precios finales
public class descuentos {

    // Devuelve el porcentaje de descuento que le corresponde al cliente
    public static double calcular(cliente cliente, double descGerente, boolean esPasaje){
        double d=0;
        // 10% si es cliente frecuente (más de 10 vuelos)
        if (cliente.descuento()){
            d=10;
        }
        // Personal de emergencia no paga pasaje 
        if (esPasaje){
            if (cliente.isEmergencia()){
                d=100;
            }
        }
        // El descuento del gerente se usa solo si es mayor al que ya tiene
        if (descGerente>d){
            d=descGerente;
        }
        // El descuento nunca puede pasar el 100%
        if (d>100){
            d=100;
        }
        return d;
    }

    // Precio final del pasaje con descuento aplicado
    public static int cotizarPasaje(vuelo vuelo, cliente cliente, double descGerente){
        int precio=vuelo.getDestino().getPrecio();
        double d=calcular(cliente, descGerente, true);
        return (int)(precio-precio*d/100);
    }

    // Precio final de la encomienda con descuento aplicado
    public static int cotizarEncomienda(vuelo vuelo, cliente cliente, int kg, double descGerente){
        int precio=kg*vuelo.getDestino().getPrecioKg();
        double d=calcular(cliente, descGerente, false);
        return (int)(precio-precio*d/100);
    }
}
