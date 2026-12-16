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
    private String rutDescGerente=""; //aca guardo pa quien quedo el descuento
    private boolean estadoEmergencia;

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
        return buscarCliente(rut)!=null;
    }

    public cliente buscarCliente(String rut){
        for (cliente c:clientes){
            if(c.getRut().equals(rut)){ //compara el rut con el de la lista existente
                return c; //devuelvo el mismo cliente que usan las reservas
            }
        }
        return null;
    }

    public boolean agregarCliente(cliente cliente){ //si el cliente no existe osea el rut
        if (existeCliente(cliente.getRut())){
            return false; //revisa si existe usando el metodo existeClietne, si retorna da false
        }
        clientes.add(cliente);
        return true; //si lo agrega retorna true
    }

    public boolean editarCliente(String rut, String nombre, int cant, boolean emergencia){
        cliente c=buscarCliente(rut);
        if (c==null){
            return false;
        }
        if (nombre.isEmpty()){
            return false;
        }
        if (cant<0){
            return false;
        }
        c.setNombre(nombre); //edito el cliente que ya estaba en vez de cambiar el objeto
        c.setCantVuelos(cant);
        c.setEmergencia(emergencia);
        return true;
    }

    public boolean eliminarCliente(String rut){
        cliente c=buscarCliente(rut);
        if (c==null){
            return false;
        }
        for (pasaje p:pasajes){
            if (p.getCliente().getRut().equals(rut)){ //si tiene una reserva todavia lo necesito
                return false;
            }
        }
        for (encomienda e:encomiendas){
            if (e.getCliente().getRut().equals(rut)){
                return false;
            }
        }
        if (rutDescGerente.equals(rut)){
            setDescGerente("",0); //si se borra el cliente tambien saco su descuento pendiente
        }
        clientes.remove(c);
        return true;
    }

    public void agregarVuelo(vuelo vuelo){
        vuelos.add(vuelo);
    }

    public void agregarVuelos(ArrayList<vuelo> lista){
        for (vuelo v:lista){
            if (v.isExtraordinario()){
                agregarVuelo(v);
            }
            else if (!existeVueloRegular(v)){
                agregarVuelo(v); //si no estaba lo guardo, asi no pierdo los asientos que ya se reservaron
            }
        }
    }

    private boolean existeVueloRegular(vuelo nuevo){
        for (vuelo v:vuelos){
            if (!v.isExtraordinario()){ //los extra van aparte asi que no los cuento aca
                if (v.getFecha().equals(nuevo.getFecha())){
                    if (v.getHora().equals(nuevo.getHora())){
                        if (v.getDestino().getNombre().equals(nuevo.getDestino().getNombre())){
                            return true; //si las 3 cosas coinciden es pq ya estaba guardado
                        }
                    }
                }
            }
        }
        return false;
    }
    public double getDescGerente(){
        if (!rutDescGerente.isEmpty()){
            return 0; //el descuento con rut se consulta pasando el cliente
        }
        return descGerente;
    }

    public void setDescGerente(double descuento){
        setDescGerente("", descuento); //esta version recibe solo el porcentaje
    }

    void setDescGerente(String rut, double descuento){
        if (descuento>=0){
            if (descuento<=100){
                descGerente=descuento;
                rutDescGerente=rut;
            }
        }
    }

    public double descuentoPara(cliente c){
        if (rutDescGerente.isEmpty()){
            return descGerente;
        }
        if (rutDescGerente.equals(c.getRut())){
            return descGerente;
        }
        return 0;
    }

    void usarDescGerente(cliente c){
        if (descuentoPara(c)>0){
            setDescGerente("",0); //se acaba al vender, si falla la venta queda pendiente
        }
    }

    public boolean isEstadoEmergencia(){
        return estadoEmergencia;
    }

    public void setEstadoEmergencia(boolean estadoEmergencia){
        this.estadoEmergencia=estadoEmergencia;
    }
}
