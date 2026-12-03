package com.poo;
//integrantes cristobal cisterna y enzo paulone

import com.poo.sistema.registro;
import com.poo.sistema.destino;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.time.LocalDate;
import java.time.LocalTime;
import com.poo.sistema.gerente;
import com.poo.sistema.avion;
import com.poo.sistema.cessna208;
import com.poo.sistema.vuelo;

public class wGerente {
    private registro r;

    public wGerente(registro datos){
        r=datos;
    }

    public VBox crear(){
        Label titulo=new Label("gestion de gerente");
        Label mensaje=new Label();

        ComboBox<String> comboDestino=new ComboBox<>();

        for(destino d:r.getDestinos()){
            comboDestino.getItems().add(d.getNombre());
        }

        TextField fecha=new TextField();
        fecha.setPromptText("fecha |aaaa-mm-dd");

        TextField hora=new TextField();
        hora.setPromptText("hora |HH:MM|");

        Button crear=new Button("crear vuelo extraordinario");
        crear.setOnAction(event->{
            if (comboDestino.getValue()==null){
                mensaje.setText("seleccione un destino");
            }
            else if(fecha.getText().isEmpty()){
                mensaje.setText("ingrese una fecha");
            }
            else if(hora.getText().isEmpty()){
                mensaje.setText("ingrese una hora");
            }
            else{
                destino destinoSel=null;
                for(destino d:r.getDestinos()){
                    if(d.getNombre().equals(comboDestino.getValue())){
                        destinoSel=d;
                    }
                }
            

                gerente g=new gerente("gerente", "", "gerente");

                vuelo nuevo=g.vueloEx(destinoSel, new cessna208(), LocalDate.parse(fecha.getText()),LocalTime.parse(hora.getText()));

                r.agregarVuelo(nuevo);
                mensaje.setText("vuelo extraordinario creado");
            }
        });

        VBox layout=new VBox(10,titulo,new Label("destino"),comboDestino,new Label("fecha: "),fecha,new Label("hora: "),hora,crear,mensaje);

        return layout;
    }
}
