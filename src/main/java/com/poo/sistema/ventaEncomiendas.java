package com.poo.sistema;
//integrantes cristobal cisterna y enzo paulone

public class ventaEncomiendas {

    // Devuelve true si la venta se concretoy en caso contrario devuelve false
    public static boolean vender(registro registro, asistente asistente, vuelo vuelo, cliente cliente, int kg, String fecha, String mPago, double descGerente){
        return vender(registro,asistente,vuelo,cliente,kg,fecha,mPago);
    }

    public static boolean vender(registro registro, asistente asistente, vuelo vuelo, cliente cliente, int kg, String fecha, String mPago){
        if (mPago==null){
            return false;
        }
        if (mPago.isEmpty()){ //si no hay medio de pago todavia no confirmo la venta
            return false;
        }
        if (kg<=0){// verificamos que el peso sea positivo
            return false;
        }
        cliente guardado=registro.buscarCliente(cliente.getRut());
        if (guardado!=null){
            cliente=guardado; //si el rut ya estaba uso ese cliente y su historial
        }
        encomienda encomienda=asistente.encomienda(vuelo, cliente, kg);
        if (!encomienda.confirmar()){
            return false;
        }
        int precio=encomienda.calcularPrecio();
        double d=descuentos.calcular(cliente,registro.descuentoPara(cliente),false,registro.isEstadoEmergencia());
        venta venta=new venta(fecha,mPago,d);
        venta.totalV(precio);
        encomienda.setVenta(venta); //dejo la venta junto al servicio pa poder cancelarla despues
        registro.usarDescGerente(cliente);
        registro.agregarCliente(cliente);
        registro.getEncomiendas().add(encomienda);
        registro.getVentas().add(venta);
        return true;
    }
}
