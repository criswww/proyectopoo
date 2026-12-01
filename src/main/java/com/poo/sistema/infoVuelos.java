package com.poo.sistema;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import com.poo.sistema.avion;
import com.poo.sistema.cessna208;
import com.poo.sistema.cessna310;
import com.poo.sistema.let410;
import com.poo.sistema.destino;
import com.poo.sistema.vuelo;
import com.poo.sistema.cliente;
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
    public static ArrayList<vuelo>cVuelos(ArrayList<destino>destino){
        ArrayList<vuelo> vuelos=new ArrayList<>();
        LocalDate fecha=LocalDate.of(2026, 11, 30);
        LocalTime hora=LocalTime.if(17,03);

        for (destino destino:destinos){
            vuelos.add(new vuelo(destino,cessna208(), fecha, hora, false));
        }
        return vuelos
    }
}
