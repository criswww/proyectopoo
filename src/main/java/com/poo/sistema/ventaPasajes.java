package com.poo.sistema;
//integrantes cristobal cisterna y enzo paulone
public class ventaPasajes {

     // Devuelve true si la venta se concretoy en caso contrario devuelve false, lo mismo que ventaEncomiendas
     //funciona casi exactamente igual que ventaEncomienda
    public static boolean vender(registro registro, asistente asistente, vuelo vuelo, cliente cliente, int numAsiento, String fecha, String mPago, double descGerente){
        if (numAsiento<1){//nos aseguramos que el asiento realmente exista
            return false;
        }
        if (numAsiento>vuelo.getAsientos().length){
            return false;
        }
        
        asiento asiento=vuelo.getAsientos()[numAsiento-1];
        pasaje pasaje=asistente.pasaje(vuelo, cliente, asiento); // El asistente crea el pasaje y el cliente debe confirmarlo
        if (!pasaje.confirmar()){
            return false;
        }
        int precio=pasaje.calcularPrecio();
        venta venta=new venta(fecha, mPago, descuentos.calcular(cliente, descGerente, true)); // Se crea la venta aplicando el descuento correspondiente
        venta.totalV(precio);
        // Se guardan los datos en el registro y se suma un vuelo al cliente (para su descuento por frecuencia)
        registro.agregarCliente(cliente);
        cliente.sumarVuelo();
        registro.getPasajes().add(pasaje);
        registro.getVentas().add(venta);
        return true;
    }
}
