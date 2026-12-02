package com.poo.sistema;

// Se encarga de realizar la venta de una encomienda 
public class ventaEncomiendas {

    // Devuelve true si la venta se concreto, false si algo fallo
    public static boolean vender(registro registro, asistente asistente, vuelo vuelo, cliente cliente, int kg, String fecha, String mPago, double descGerente){
        // El peso debe ser positivo
        if (kg<=0){
            return false;
        }
        // El asistente crea la encomienda y el cliente debe confirmarla
        encomienda encomienda=asistente.encomienda(vuelo, cliente, kg);
        if (!encomienda.confirmar()){
            return false;
        }
        int precio=encomienda.calcularPrecio();
        // Se crea la venta aplicando el descuento correspondiente (false = no es pasaje
        venta venta=new venta(fecha, mPago, descuentos.calcular(cliente, descGerente, false));
        venta.totalV(precio);
        // Se guardan todos los datos en el registro general
        registro.agregarCliente(cliente);
        registro.getEncomiendas().add(encomienda);
        registro.getContador().sumarEncomienda();
        registro.getVentas().add(venta);
        return true;
    }
}
