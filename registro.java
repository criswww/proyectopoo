package com.poo.sistema;
import java.util.ArrayList;

public class registro {
    private ArrayList<destino> destinos;
    private ArrayList<vuelo> vuelos;
    private ArrayList<cliente> clientes;
    private ArrayList<pasaje> pasajes;
    private ArrayList<encomienda> encomiendas;
    private ArrayList<venta> ventas;
    private contador contador;

    public registro(ArrayList<destino> destinos){
        this.destinos=destinos;
        this.vuelos=new ArrayList<>();
        this.clientes=new ArrayList<>();
        this.pasajes=new ArrayList<>();
        this.encomiendas=new ArrayList<>();
        this.ventas=new ArrayList<>();
        this.contador=new contador();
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

    public contador getContador(){
        return contador;
    }

    public void agregarCliente(cliente cliente){
        if (!buscador.existeCliente(this, cliente.getRut())){
            clientes.add(cliente);
        }
    }

    public void agregarVuelo(vuelo vuelo){
        vuelos.add(vuelo);
        contador.sumarVuelo();
    }

    public void agregarVuelos(ArrayList<vuelo> lista){
        for (vuelo v:lista){
            agregarVuelo(v);
        }
    }
}
