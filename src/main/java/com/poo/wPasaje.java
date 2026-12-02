package com.poo;
//integrantes cristobal cisterna y enzo paulone

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import com.poo.sistema.destino;
import com.poo.sistema.infoVuelos;

public class wPasaje {
    public void mostrar(){
        TextField rut=new TextField();

        ComboBox<String> comboDestino=new ComboBox<>();
        ArrayList<destino> destinos=infoVuelos.cDestinos();
        for (destino d:destinos){
            comboDestino.getItems().add(d.getNombre());
        }

        TextField hora=new TextField();
        TextField fecha=new TextField();
        ComboBox<String> comboAsiento=new ComboBox<>();
        Label precio=new Label("11");
        TextField mPago=new TextField();
        Button connfirmar= new Button("confirmar");
        Label msg=new Label();
        

        GridPane grid=new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(new Label("rut cliente: "),0,0);
        grid.add(rut,1,0);
        grid.add(new Label("destino: "),0,1);
        grid.add(comboDestino,1,1);
        grid.add(new Label("fecha (dia/mes/año): "),0,2);
        grid.add(fecha,1,2);
        grid.add(new Label("hora: "),0,3);
        grid.add(hora,1,3);
        grid.add(new Label("asiento: "),0,4);
        grid.add(comboAsiento,1,4);
        grid.add(new Label("precio: "),0,5);
        grid.add(precio,1,5);
        grid.add(new Label("metodo de pago: "),0,6);
        grid.add(mPago,1,6);
        grid.add(connfirmar,1,7);
        grid.add(msg,1,8);

        Stage ventana=new Stage();
        Scene esc=new Scene(grid,400,400);
        ventana.setTitle("Reserva pasaje");
        ventana.setScene(esc);
        ventana.show();


    }
    
}
