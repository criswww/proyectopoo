package com.poo;
//integrantes cristobal cisterna y enzo paulone

import java.time.LocalDate;
import java.time.LocalTime;
import com.poo.sistema.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class wGerente {
    private registro r;

    public wGerente(registro datos){
        r=datos;
    }

    public VBox crear(){
        gerente g=new gerente("gerente","","gerente");
        Label mensaje=new Label();
        ComboBox<String> comboDestino=new ComboBox<>();
        for(destino d:r.getDestinos()){
            comboDestino.getItems().add(d.getNombre());
        }
        ComboBox<LocalDate> fecha=new ComboBox<>();
        fecha.getItems().add(LocalDate.now());
        for(vuelo v:r.getVuelos()){
            boolean existe=false;
            for(LocalDate dia:fecha.getItems()){
                if(dia.equals(v.getFecha())){
                    existe=true;
                }
            }
            if(!existe){
                fecha.getItems().add(v.getFecha());
            }
        }
        fecha.setValue(LocalDate.now()); //parto mostrando los vuelos de hoy
        ComboBox<Integer> hora=new ComboBox<>();
        ComboBox<Integer> minuto=new ComboBox<>();
        for(int i=0;i<24;i++){
            hora.getItems().add(i);
        }
        for(int i=0;i<60;i++){
            minuto.getItems().add(i);
        }
        hora.setValue(8);
        minuto.setValue(0);
        ComboBox<String> modelo=new ComboBox<>();
        modelo.getItems().addAll("Cessna 208","Cessna 310","LET 410");
        modelo.setValue("Cessna 208");

        Button crear=new Button("crear vuelo extraordinario");
        crear.setOnAction(event->{
            if(comboDestino.getValue()==null){
                mensaje.setText("seleccione un destino");
            }
            else{
                for(destino d:r.getDestinos()){
                    if(d.getNombre().equals(comboDestino.getValue())){
                        avion a=new cessna208();
                        if(modelo.getValue().equals("Cessna 310")){
                            a=new cessna310();
                        }
                        else if(modelo.getValue().equals("LET 410")){
                            a=new let410();
                        }
                        r.agregarVuelo(g.vueloEx(d,a,fecha.getValue(),LocalTime.of(hora.getValue(),minuto.getValue())));
                        mensaje.setText("vuelo extraordinario creado");
                    }
                }
            }
        });

        TextField rut=new TextField();
        rut.setPromptText("rut del cliente");
        ComboBox<Integer> descuento=new ComboBox<>();
        for(int i=0;i<=100;i++){
            descuento.getItems().add(i);
        }
        descuento.setValue(0);
        Button aplicar=new Button("autorizar descuento");
        aplicar.setOnAction(event->{
            if(g.autorizarDescuento(r,rut.getText(),descuento.getValue())){
                mensaje.setText("descuento de "+descuento.getValue()+"% para el rut "+rut.getText());
            }
            else{
                mensaje.setText("ingrese el rut de un cliente registrado");
            }
        });

        CheckBox emergencia=new CheckBox("estado de emergencia");
        emergencia.setSelected(r.isEstadoEmergencia());
        emergencia.setOnAction(event->{
            r.setEstadoEmergencia(emergencia.isSelected()); //aca se habilita la exencion de pasajes
        });

        Button consultar=new Button("consultar resumen");
        Label resumen=new Label();
        consultar.setOnAction(event->{
            LocalDate dia=fecha.getValue();
            resumen.setText(g.resVentas(r.getVentas(),dia+"")+"\n"+g.resVuelos(r.getVuelos(),dia));
        });

        HBox dia=new HBox(10,new Label("fecha"),fecha,consultar);
        HBox horaVuelo=new HBox(10,new Label("hora"),hora,new Label("minuto"),minuto);
        HBox desc=new HBox(10,rut,descuento,new Label("%"),aplicar);
        HBox vuelo=new HBox(10,comboDestino,modelo,crear);
        return new VBox(10,new Label("gestion de gerente"),dia,resumen,new Label("vuelo extraordinario"),horaVuelo,vuelo,
                new Label("descuento especial"),desc,emergencia,mensaje);
    }
}
