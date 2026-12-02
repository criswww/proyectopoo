package com.poo.sistema;
//integrantes cristobal cisterna y enzo paulone

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class main extends Application{
    @Override 
    public void start(Stage ventana){
        Label texto=new Label("Aerochinquihue");
        StackPane raiz= new StackPane(texto);
        Scene escena=new Scene(raiz,400,400);
        ventana.setTitle("aerochinquihue");
        ventana.setScene(escena);
        ventana.show();
    }
    public static void main(String[]args){
        launch(args); 
    }
    
}
