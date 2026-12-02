package com.poo.sistema;

public class ventaPasajes {

    public static boolean vender(registro registro, asistente asistente, vuelo vuelo, cliente cliente, int numAsiento, String fecha, String mPago, double descGerente){
        if (numAsiento<1){
            return false;
        }
        if (numAsiento>vuelo.getAsientos().length){
            return false;
        }
        asiento asiento=vuelo.getAsientos()[numAsiento-1];
        pasaje pasaje=asistente.pasaje(vuelo, cliente, asiento);
        if (!pasaje.confirmar()){
            return false;
        }
        int precio=pasaje.calcularPrecio();
        venta venta=new venta(fecha, mPago, descuentos.calcular(cliente, descGerente, true));
        venta.totalV(precio);
        registro.agregarCliente(cliente);
        cliente.sumarVuelo();
        registro.getPasajes().add(pasaje);
        registro.getContador().sumarPasaje();
        registro.getVentas().add(venta);
        return true;
    }
}