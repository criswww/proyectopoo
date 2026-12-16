package com.poo.sistema;
//integrantes cristobal cisterna y enzo paulone
public class ventaPasajes {

    //las pantallas consultan el descuento que autorizo el gerente en el registro
    public static boolean vender(registro registro, asistente asistente, vuelo vuelo, cliente cliente, int numAsiento, String fecha, String mPago, double descGerente){
        return vender(registro,asistente,vuelo,cliente,numAsiento,fecha,mPago);
    }

    public static boolean vender(registro registro, asistente asistente, vuelo vuelo, cliente cliente, int numAsiento, String fecha, String mPago){
        if (mPago==null){
            return false;
        }
        if (mPago.isEmpty()){ //si no hay medio de pago todavia no confirmo la venta
            return false;
        }
        if (numAsiento<1){//nos aseguramos que el asiento realmente exista
            return false;
        }
        if (numAsiento>vuelo.getAsientos().length){
            return false;
        }
        
        for (pasaje p:registro.getPasajes()){
            if (p.getVuelo()==vuelo){ //puede viajar otro dia al mismo destino
                if (p.getCliente().getRut().equals(cliente.getRut())){
                    return false; //ya tiene un pasaje en este vuelo
                }
            }
        }
        asiento asiento=vuelo.getAsientos()[numAsiento-1];
        cliente guardado=registro.buscarCliente(cliente.getRut());
        if (guardado!=null){
            cliente=guardado; //si el rut ya estaba uso ese cliente y su historial
        }
        pasaje pasaje=asistente.pasaje(vuelo, cliente, asiento);
        if (!pasaje.confirmar()){
            return false;
        }
        int precio=pasaje.calcularPrecio();
        double d=descuentos.calcular(cliente,registro.descuentoPara(cliente),true,registro.isEstadoEmergencia());
        venta venta=new venta(fecha,mPago,d);
        venta.totalV(precio);
        pasaje.setVenta(venta); //dejo la venta junto al servicio pa poder cancelarla despues
        registro.usarDescGerente(cliente);
        registro.agregarCliente(cliente);
        cliente.sumarVuelo();
        registro.getPasajes().add(pasaje);
        registro.getVentas().add(venta);
        return true;
    }
}
