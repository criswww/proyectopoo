package com.poo.sistema;

public class ventaEncomiendas {

    public static boolean vender(registro registro, asistente asistente, vuelo vuelo, cliente cliente, int kg, String fecha, String mPago, double descGerente){
        if (kg<=0){
            return false;
        }
        encomienda encomienda=asistente.encomienda(vuelo, cliente, kg);
        if (!encomienda.confirmar()){
            return false;
        }
        int precio=encomienda.calcularPrecio();
        venta venta=new venta(fecha, mPago, descuentos.calcular(cliente, descGerente, false));
        venta.totalV(precio);
        registro.agregarCliente(cliente);
        registro.getEncomiendas().add(encomienda);
        registro.getContador().sumarEncomienda();
        registro.getVentas().add(venta);
        return true;
    }
}