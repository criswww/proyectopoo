package com.poo.sistema;
//integrantes cristobal cisterna y enzo paulone

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
public class infoVuelos {
    public static ArrayList<destino>cDestinos(){
        ArrayList<destino>destinos=new ArrayList<>();
        destinos.add(new destino("cochamo",20000,5000));
        destinos.add(new destino("puelo bajo", 20000,5000));
        destinos.add(new destino("contao",20000,5000));
        destinos.add(new destino("rio negro", 25000,6000));
        destinos.add(new destino("pupelde",25000,6000));
        destinos.add(new destino("chepu",30000,8000));
        destinos.add(new destino("ayacara", 30000, 8000));
        destinos.add(new destino("pillan",40000,12000));
        destinos.add(new destino("renihue", 40000,12000));
        destinos.add(new destino("isla quenac",40000,12000));
        destinos.add(new destino("palqui",40000,12000));
        destinos.add(new destino("chaiten",50000,15000));
        destinos.add(new destino("santa barbara", 50000,15000));
        return destinos;
    }
    public static ArrayList<vuelo>cVuelos(ArrayList<destino>destinos){
        return cVuelos(destinos, LocalDate.now()); //aca saco la fecha de hoy pa cargar los vuelos
    }

    public static ArrayList<vuelo>cVuelos(ArrayList<destino>destinos, LocalDate fecha){
        ArrayList<vuelo> vuelos=new ArrayList<>();
        int hora=7; //dejo el primero a las 7 pa las pruebas
        for (destino d:destinos){ //voy creando un vuelo por cada destino
            vuelos.add(new vuelo(d,new cessna208(), fecha, LocalTime.of(hora,0), false));
            hora++;
            if (hora==20){ //si quedan destinos parto de las 7 otra vez
                hora=7;
            }
        }
        return vuelos;
    }
}
