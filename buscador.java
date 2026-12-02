package com.poo.sistema;
import java.time.LocalDate;
import java.util.ArrayList;

// Metodos de busqueda sobre los datos del registro
public class buscador {

    // Indica si ya existe un cliente con ese rut
    public static boolean existeCliente(registro registro, String rut){
        for (cliente c:registro.getClientes()){
            if (c.getRut().equals(rut)){
                return true;
            }
        }
        return false;
    }

    // Vuelos al destino y fecha indicados que aun tienen asientos libres
    public static ArrayList<vuelo> vuelosDisponibles(registro registro, String nombreDestino, LocalDate fecha){
        ArrayList<vuelo> lista=new ArrayList<>();
        for (vuelo v:registro.getVuelos()){
            if (v.getDestino().getNombre().equals(nombreDestino)){
                if (v.getFecha().equals(fecha)){
                    if (v.asientosDisp()>0){
                        lista.add(v);
                    }
                }
            }
        }
        return lista;
    }

    // Vuelos al destino indicado con capacidad de carga suficiente para los kg pedidos
    public static ArrayList<vuelo> vuelosConCarga(registro registro, String nombreDestino, int kg){
        ArrayList<vuelo> lista=new ArrayList<>();
        for (vuelo v:registro.getVuelos()){
            if (v.getDestino().getNombre().equals(nombreDestino)){
                if (kg<=v.cargaDisp()){
                    lista.add(v);
                }
            }
        }
        return lista;
    }
}
