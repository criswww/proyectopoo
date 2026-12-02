package com.poo.sistema;
//integrantes cristobal cisterna y enzo paulone

public class ventaEncomiendas {

    // Devuelve true si la venta se concretoy en caso contrario devuelve false
    public static boolean vender(registro registro, asistente asistente, vuelo vuelo, cliente cliente, int kg, String fecha, String mPago, double descGerente){
        if (kg<=0){// verificamos que el peso sea positivo
            return false;
        }
        // El asistente crea la encomienda y el cliente debe confirmarla
        encomienda encomienda=asistente.encomienda(vuelo, cliente, kg);
        if (!encomienda.confirmar()){
            return false;
        }
        int precio=encomienda.calcularPrecio();
        // Se crea la venta aplicando el descuento correspondiente (false=no es pasaje
        venta venta=new venta(fecha, mPago, descuentos.calcular(cliente, descGerente, false));
        venta.totalV(precio);
        // Se guardan todos los datos en el registro general
        registro.getEncomiendas().add(encomienda);
        registro.getVentas().add(venta);
        return true;
    }
}
