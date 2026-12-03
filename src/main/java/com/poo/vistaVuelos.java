package com.poo;
//integrantes cristobal cisterna y enzo paulone
import com.poo.sistema.registro;
import com.poo.sistema.vuelo;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class vistaVuelos {
    private registro r;

    public vistaVuelos(registro datos){
        r=datos;
    }

    public VBox crear(){
        Label titulo=new Label("vuelos");
        Label lista=new Label();

        String tx="";

        for(vuelo v:r.getVuelos()){
            tx=tx+"destino: "+v.getDestino().getNombre();
            tx=tx+" /fecha: "+v.getFecha();
            tx=tx+" /hora: "+v.getHora();
            tx=tx+" /asientos disponibles: "+v.asientosDisp();
            tx=tx+"\n";
        }
        lista.setText(tx);
        return new VBox(10,titulo,lista);
    }
    
}
