package com.poo;
//cristobal cisterna y enzo paulone
import com.poo.sistema.destino;
import com.poo.sistema.registro;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class vistaDestinos {
    private registro r;

    public vistaDestinos(registro datos){
        r=datos;
    }

    public VBox crear(){
        Label titulo=new Label("destinos");
        Label lista=new Label();

        String tx="";

        for(destino d:r.getDestinos()){
            tx=tx+d.getNombre()+" -$"+d.getPrecio();
            tx=tx+" -$"+d.getPrecioKg()+" por kg \n";
        }

        lista.setText(tx);
        return new VBox(10,titulo,lista);
    }
    
}
