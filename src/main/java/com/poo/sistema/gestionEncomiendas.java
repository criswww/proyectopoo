package com.poo.sistema;
//integrantes cristobal cisterna y enzo paulone

public class gestionEncomiendas {

    public static boolean cancelar(registro registro, int posicion){
        if (posicion<0){
            return false;
        }
        if (posicion>=registro.getEncomiendas().size()){
            return false;
        }
        encomienda encomienda=registro.getEncomiendas().get(posicion);
        if (!encomienda.getVuelo().agregarCarga(0-encomienda.getKg())){
            return false; //si no pude devolver los kilos dejo el registro como estaba
        }
        if (encomienda.getVenta()!=null){
            registro.getVentas().remove(encomienda.getVenta());
        }
        registro.getEncomiendas().remove(posicion);
        return true;
    }
}
