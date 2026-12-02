package com.poo.sistema;
//integrantes cristobal cisterna y enzo paulone

import java.time.LocalDate;
import java.util.ArrayList;

public class buscador {

    public static boolean existeCliente(registro registro, String rut){
        for (cliente c:registro.getClientes()){
            if (c.getRut().equals(rut)){
                return true;
            }
        }
        return false;
    }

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