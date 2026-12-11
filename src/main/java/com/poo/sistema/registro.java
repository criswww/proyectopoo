package com.poo.sistema;
//integrantes cristobal cisterna y enzo paulone

import java.util.ArrayList;

public class registro {
    private ArrayList<destino> destinos;
    private ArrayList<vuelo> vuelos;
    private ArrayList<cliente> clientes;
    private ArrayList<pasaje> pasajes;
    private ArrayList<encomienda> encomiendas;
    private ArrayList<venta> ventas;
    private double descGerente=0;

    public registro(ArrayList<destino> destinos){
        this.destinos=destinos;
        this.vuelos=new ArrayList<>();
        this.clientes=new ArrayList<>();
        this.pasajes=new ArrayList<>();
        this.encomiendas=new ArrayList<>();
        this.ventas=new ArrayList<>();
    }

    public ArrayList<destino> getDestinos(){
        return destinos;
    }

    public ArrayList<vuelo> getVuelos(){
        return vuelos;
    }

    public ArrayList<cliente> getClientes(){
        return clientes;
    }

    public ArrayList<pasaje> getPasajes(){
        return pasajes;
    }

    public ArrayList<encomienda> getEncomiendas(){
        return encomiendas;
    }

    public ArrayList<venta> getVentas(){
        return ventas;
    }

    public boolean existeCliente(String rut){ //este metodo recorre los clientes para verificar los ruts
        for (cliente c:clientes){
            if(c.getRut().equals(rut)){ //compara el rut con el de la lista existente
                return true; //si coinciden devuelve el true para dejarlo como existente
            }
        }
        return false;
    }

    public boolean agregarCliente(cliente cliente){ //si el cliente no existe osea el rut
        if (existeCliente(cliente.getRut())){
            return false; //revisa si existe usando el metodo existeClietne, si retorna da false
        }
        clientes.add(cliente);
        return true; //si lo agrega retorna true
    }

    public void agregarVuelo(vuelo vuelo){
        vuelos.add(vuelo);
    }

    public void agregarVuelos(ArrayList<vuelo> lista){
        for (vuelo v:lista){
            agregarVuelo(v);
        }
    }
    public double getDescGerente(){
    return descGerente;
}

public void setDescGerente(double descuento){
    descGerente=descuento;
}
}