package com.poo.sistema;
//integrantes cristobal cisterna y enzo paulone

public class asistente extends persona{
    private String usuario;

    public asistente(String nombre, String rut, String usuario){
        super(nombre,rut);
        this.usuario=usuario;
    }

    public String getUsuario(){
        return usuario;
    }

    public encomienda encomienda(vuelo vuelo, cliente cliente, int kg){
        encomienda encomienda=new encomienda(vuelo, cliente, kg);
        return encomienda;
    }
    
    public pasaje pasaje(vuelo vuelo, cliente cliente, asiento asiento){
        pasaje pasaje=new pasaje(vuelo, cliente, asiento);
        return pasaje;
    }
}
