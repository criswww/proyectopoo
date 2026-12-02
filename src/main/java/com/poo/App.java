package com.poo;
//integrantes enzo paulone y cristobal cisterna
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import com.poo.sistema.cliente;
import com.poo.sistema.infoVuelos;
import com.poo.sistema.registro;

public class App extends Application {

    private Stage ventana;
    private registro r; //dejamos las listas de registro en r
    private  String usuario;
    private String perfil;

    @Override
    public void start(Stage stage) {
        ventana=stage;
        r=new registro(infoVuelos.cDestinos());
        r.agregarVuelos(infoVuelos.cVuelos(r.getDestinos()));

        login();
        stage.setTitle("aerochinquihue");
        stage.show();
    }

    private void home(){
        Button bInicio=new Button("volver al inicio");
        Button bPasajes=new Button("comprar pasajes");
        Button bEncomiendas=new Button("enviar encomienda");
        Button bVuelos=new Button("vuelos");
        Button bClientes=new Button("clientes");
        Button bVentas=new Button("ventas");
        Button bGerente=new Button("gerente");
        Button bCerrar=new Button("cerrar sesion");

        VBox menu=new VBox(10,bInicio,bPasajes,bEncomiendas,bVuelos,bClientes,bVentas,bGerente,bCerrar);
        
        BorderPane layout=new BorderPane();
        layout.setTop(new Label("aerochinquihue - "+usuario+" ("+perfil+")"));
        layout.setLeft(menu);
        layout.setCenter(vista("inicio"));

        bInicio.setOnAction(event->{layout.setCenter(vista("inicio"));});
        bPasajes.setOnAction(event->{layout.setCenter(vista("comprar pasajes"));});
        bEncomiendas.setOnAction(event->{layout.setCenter(vista("enviar encomienda"));});
        bVuelos.setOnAction(event->{layout.setCenter(vista("vuelos"));});
        bClientes.setOnAction(event->{layout.setCenter(vista("clientes"));});
        bVentas.setOnAction(event->{layout.setCenter(vista("ventas"));});
        bGerente.setOnAction(event->{layout.setCenter(vista("gerente"));});
        bCerrar.setOnAction(event->{login();});

        ventana.setScene(new Scene(layout,900,500));
    }

    private void login(){
        TextField usuarioL=new TextField();
        ComboBox<String> comboPerfil=new ComboBox<>();
        comboPerfil.getItems().addAll("Asistente","Gerente");
        Button ingresar=new Button("ingresar");
        Label mensaje=new Label();
        
        ingresar.setOnAction(event->{
            if (usuarioL.getText().isEmpty()){
                mensaje.setText("ingrese usuario");
            } 
            else{
                usuario=usuarioL.getText();
                perfil=comboPerfil.getValue();
                home();
            }
        });
    }

    private VBox vista(String nombre){
        if (nombre.equals("clientes")){
            return new vistaClientes(r).crear();
        }
        return new VBox(new Label(nombre));
    }        

    public static void main(String[] args) {
        launch(args);
        
    }
}