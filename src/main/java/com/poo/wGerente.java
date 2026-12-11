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
        TextField descuento=new TextField();
descuento.setPromptText("porcentaje de descuento");

Button aplicar=new Button("aplicar descuento");

aplicar.setOnAction(event->{
    try{
        double d=Double.parseDouble(descuento.getText());

        if(d>=0 && d<=100){
            r.setDescGerente(d);
            mensaje.setText("descuento aplicado: "+d+"%");
        }
        else{
            mensaje.setText("ingrese un descuento entre 0 y 100");
        }
    }
    catch(NumberFormatException e){
        mensaje.setText("ingrese un numero valido");
    }
});
TextField fechaVentas=new TextField();
fechaVentas.setPromptText("fecha |aaaa-mm-dd|");

Button consultar=new Button("consultar ventas");
Label resumen=new Label();

consultar.setOnAction(event->{
    if(fechaVentas.getText().isEmpty()){
        resumen.setText("ingrese una fecha");
    }
    else{
        gerente g=new gerente("gerente","","gerente");
        resumen.setText(g.resVentas(r.getVentas(),fechaVentas.getText()));
    }
});
        VBox layout=new VBox(10,titulo,new Label("destino"),comboDestino,new Label("fecha: "),fecha,new Label("hora: "),hora,crear,mensaje);
        layout.getChildren().add(new Label("descuento especial"));
layout.getChildren().add(descuento);
layout.getChildren().add(aplicar);

layout.getChildren().add(new Label("consulta de ventas diarias"));
layout.getChildren().add(fechaVentas);
layout.getChildren().add(consultar);
layout.getChildren().add(resumen);
        return layout;
    }
}
