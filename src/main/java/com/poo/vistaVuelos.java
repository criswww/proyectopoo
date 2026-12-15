package com.poo;
//integrantes cristobal cisterna y enzo paulone
import com.poo.sistema.registro;
import com.poo.sistema.vuelo;

import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class vistaVuelos {
    private registro r;

    public vistaVuelos(registro datos){
        r=datos;
    }

    public VBox crear(){
        Label titulo=new Label("vuelos");
        Label lista=new Label();

        TextField fecha=new TextField();
        fecha.setPromptText("aaaa-mm-dd");
        TextField hora=new TextField();
        hora.setPromptText("HH:mm");
        Button buscar=new Button("buscar");
        buscar.setOnAction(event->{mostrar(lista,fecha.getText(),hora.getText());});
        mostrar(lista,"","");
        return new VBox(10,titulo,new HBox(10,fecha,hora,buscar),lista);
    }

    private void mostrar(Label lista, String fecha, String hora){
        String tx="";
        for(vuelo v:r.getVuelos()){
            boolean coincide=true; //si el filtro esta vacio dejo pasar el vuelo
            if(!fecha.isEmpty()){
                if(!fecha.equals(v.getFecha()+"")){
                    coincide=false;
                }
            }
            if(!hora.isEmpty()){
                if(!hora.equals(v.getHora()+"")){
                    coincide=false;
                }
            }
            if(coincide){
                tx=tx+v.getDestino().getNombre()+" / "+v.getFecha()+" / "+v.getHora();
                tx=tx+" / asientos: "+v.asientosDisp()+" / carga: "+v.cargaDisp()+" kg\n";
            }
        }
        if(tx.isEmpty()){
            tx="no se encontraron vuelos";
        }
        lista.setText(tx);
    }
    
}
