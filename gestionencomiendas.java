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
        encomienda.getVuelo().agregarCarga(0-encomienda.getKg());
        registro.getEncomiendas().remove(posicion);
        return true;
    }
}