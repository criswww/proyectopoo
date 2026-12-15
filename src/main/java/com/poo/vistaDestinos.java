package com.poo;
//cristobal cisterna y enzo paulone
import com.poo.sistema.destino;
import com.poo.sistema.registro;

import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class vistaDestinos {
    private registro r;

    public vistaDestinos(registro datos){
        r=datos;
    }

    public VBox crear(){
        Label titulo=new Label("destinos");
        GridPane lista=new GridPane(); //cada tarifa queda en su columna
        lista.setHgap(20);
        lista.setVgap(6);
        lista.add(new Label("destino"),0,0);
        lista.add(new Label("pasaje"),1,0);
        lista.add(new Label("carga por kg"),2,0);
        int fila=1;
        for(destino d:r.getDestinos()){
            lista.add(new Label(d.getNombre()),0,fila);
            lista.add(new Label("$"+d.getPrecio()),1,fila);
            lista.add(new Label("$"+d.getPrecioKg()),2,fila);
            fila++;
        }
        return new VBox(10,titulo,lista);
    }
    
}
