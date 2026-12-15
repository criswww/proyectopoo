package com.poo.sistema;
//integrantes cristobal cisterna y enzo paulone

public class gestionPasajes {

    public static boolean cancelar(registro registro, int posicion){
        if (posicion<0){
            return false;
        }
        if (posicion>=registro.getPasajes().size()){
            return false;
        }
        pasaje pasaje=registro.getPasajes().get(posicion);
        pasaje.getVuelo().cancelarAsiento(pasaje.getAsiento());
        pasaje.getCliente().restarVuelo();
        if (pasaje.getVenta()!=null){
            registro.getVentas().remove(pasaje.getVenta()); //ya no tiene que salir en el total vendido
        }
        registro.getPasajes().remove(posicion);
        return true;
    }
}
