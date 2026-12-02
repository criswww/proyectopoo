package com.poo.sistema;

// Se encarga de realizar la venta de un pasaje
public class ventaPasajes {

    // Devuelve true si la venta se concreto, false si algo fallo
    public static boolean vender(registro registro, asistente asistente, vuelo vuelo, cliente cliente, int numAsiento, String fecha, String mPago, double descGerente){
        // Valida que el numero de asiento exista en el avion
        if (numAsiento<1){
            return false;
        }
        if (numAsiento>vuelo.getAsientos().length){
            return false;
        }
        
        asiento asiento=vuelo.getAsientos()[numAsiento-1];
        // El asistente crea el pasaje y el cliente debe confirmarlo
        pasaje pasaje=asistente.pasaje(vuelo, cliente, asiento);
        if (!pasaje.confirmar()){
            return false;
        }
        int precio=pasaje.calcularPrecio();
        // Se crea la venta aplicando el descuento correspondiente (true = es pasaje)
        venta venta=new venta(fecha, mPago, descuentos.calcular(cliente, descGerente, true));
        venta.totalV(precio);
        // Se guardan los datos en el registro y se suma un vuelo al cliente (para su descuento por frecuencia)
        registro.agregarCliente(cliente);
        cliente.sumarVuelo();
        registro.getPasajes().add(pasaje);
        registro.getContador().sumarPasaje();
        registro.getVentas().add(venta);
        return true;
    }
}
