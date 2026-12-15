package com.poo.sistema;
//integrantes cristobal cisterna y enzo paulone

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
public class gerente extends persona{
    private String usuario;

    public gerente(String nombre, String rut, String usuario){
        super(nombre, rut);
        this.usuario=usuario;
    }

    public String getUsuario(){
        return usuario;
    }

    public vuelo vueloEx(destino destino, avion avion, LocalDate fecha, LocalTime hora){
        vuelo vuelo=new vuelo(destino, avion, fecha, hora, true);
        return vuelo;
    }

    public boolean autorizarDescuento(registro r, String rut, double porcentaje){
        if (!r.existeCliente(rut)){
            return false;
        }
        if (porcentaje>=0){
            if (porcentaje<=100){
                r.setDescGerente(rut,porcentaje); //queda listo pa la siguiente venta de ese cliente
                return true;
            }
        }
        return false;
    }

    public String resVuelos(ArrayList<vuelo> vuelos, LocalDate fecha){
        int cant=0;
        int asientos=0;
        int carga=0;
        for (vuelo v:vuelos){
            if (v.getFecha().equals(fecha)){ //sumo la disponibilidad de los vuelos de ese dia
                cant++;
                asientos=asientos+v.asientosDisp();
                carga=carga+v.cargaDisp();
            }
        }
        return "vuelos: "+cant+", asientos libres: "+asientos+", carga libre: "+carga+" kg";
    }
    
    public String resVentas(ArrayList<venta> ventas, String fecha){
        int cantidad=0;
        int suma=0;
        for (venta venta:ventas){
            if (venta.getFecha().equals(fecha)){//investigando vi que equals funciona para comparar si dicen lo mismo
                cantidad++;                      //a diferencia de == que compara si son los mismos objetos
                suma=suma+venta.getTotal();
            }
        }
        return "ventas "+fecha+": "+cantidad+" vendidos, total: "+suma;
    }
}
