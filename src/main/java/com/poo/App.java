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
        ventana.setTitle("aerochinquihue");

        login();
        ventana.show();
    }

    private void home(){
        Button bInicio=new Button("volver al inicio");
        Button bGestionPasajes=new Button("gestion de pasajes");
        Button bPasajes=new Button("comprar pasajes");
        Button bEncomiendas=new Button("enviar encomienda");
        Button bGestionEncomiendas=new Button("gestion de encomiendas");
        Button bVuelos=new Button("vuelos");
        Button bDestinos=new Button("destinos");
        Button bClientes=new Button("clientes");
        Button bVentas=new Button("ventas");
        Button bGerente=new Button("gerente");
        Button bCerrar=new Button("cerrar sesion");

        VBox menu=new VBox(10,bInicio,bPasajes,bGestionPasajes,bEncomiendas,bGestionEncomiendas,bVuelos,bDestinos,bClientes,bVentas,bGerente,bCerrar);
        menu.setAlignment(Pos.CENTER);
        //solo el gerente puede acceder a su menu
if (!perfil.equals("gerente")){
    menu.getChildren().remove(bGerente);
}
        
        BorderPane layout=new BorderPane();
        layout.setTop(new Label("aerochinquihue - "+usuario+" ("+perfil+")"));
        layout.setLeft(menu);
        layout.setCenter(vista("inicio"));

        bInicio.setOnAction(event->{layout.setCenter(vista("inicio"));});
        bPasajes.setOnAction(event->{layout.setCenter(vista("comprar pasajes"));});
        bGestionPasajes.setOnAction(event->{layout.setCenter(vista("gestion de pasajes"));});
        bEncomiendas.setOnAction(event->{layout.setCenter(vista("enviar encomienda"));});
        bGestionEncomiendas.setOnAction(event->{layout.setCenter(vista("gestion de encomiendas"));});
        bVuelos.setOnAction(event->{layout.setCenter(vista("vuelos"));});
        bDestinos.setOnAction(event->{layout.setCenter(vista("destinos"));});
        bClientes.setOnAction(event->{layout.setCenter(vista("clientes"));});
        bVentas.setOnAction(event->{layout.setCenter(vista("ventas"));});
        bGerente.setOnAction(event->{layout.setCenter(vista("gerente"));});
        bCerrar.setOnAction(event->{login();});

        ventana.setScene(new Scene(layout,900,500));
        
    }

    private void login(){
        Label titulo=new Label("aerochinquihue");
        Label LUsuario=new Label("ingrese su usuario");
        Label selPerfil=new Label("selccione perfil");

        TextField usuarioL=new TextField();
        usuarioL.setPromptText("ingrese su nombre");
        ComboBox<String> comboPerfil=new ComboBox<>();
        comboPerfil.getItems().addAll("asistente","gerente");
        comboPerfil.setPromptText("seleccione un perfil");

        Button ingresar=new Button("ingresar");
        Label mensaje=new Label();
        
        ingresar.setOnAction(event->{
            if (usuarioL.getText().isEmpty()){
                mensaje.setText("ingrese su usuario");
            }
            else if(comboPerfil.getValue()==null){
                mensaje.setText("seleccione un perfil");
            }
            else{
                usuario=usuarioL.getText();
                perfil=comboPerfil.getValue();
                home();
            }
            
        });

        VBox layout=new VBox(10,titulo,LUsuario,usuarioL,selPerfil,comboPerfil,ingresar,mensaje);
        ventana.setScene(new Scene(layout,400,350));
        layout.setAlignment(Pos.CENTER);
        usuarioL.setMaxWidth(200);

    }

private VBox vista(String nombre){
    if(nombre.equals("clientes")){
        VBox contenido=new vistaClientes(r).crear();
        contenido.setAlignment(Pos.CENTER);
        return contenido;
    }
    else if(nombre.equals("vuelos")){
        VBox contenido=new vistaVuelos(r).crear();
        contenido.setAlignment(Pos.CENTER);
        return contenido;
    }
    else if(nombre.equals("destinos")){
        VBox contenido=new vistaDestinos(r).crear();
        contenido.setAlignment(Pos.CENTER);
        return contenido;
    }
else if(nombre.equals("gerente")){
    if (!perfil.equals("gerente")){
        return new VBox(new Label("acceso no permitido"));
    }
    VBox contenido=new wGerente(r).crear();
    contenido.setAlignment(Pos.CENTER);
    return contenido;
}
else if(nombre.equals("comprar pasajes")){
    VBox contenido=new wPasaje().crear(r,usuario,perfil);
    contenido.setAlignment(Pos.CENTER);
    return contenido;
}
else if(nombre.equals("enviar encomienda")){
    VBox contenido=new wEncomienda().crear(r,usuario,perfil);
    contenido.setAlignment(Pos.CENTER);
    return contenido;
}
else if(nombre.equals("gestion de pasajes")){
    VBox contenido=new wGestionPasajes(r).crear();
    contenido.setAlignment(Pos.CENTER);
    return contenido;
}
else if(nombre.equals("gestion de encomiendas")){
    VBox contenido=new wGestionEncomiendas(r).crear();
    contenido.setAlignment(Pos.CENTER);
    return contenido;
}
else if(nombre.equals("ventas")){
    VBox contenido=new vistaVentas(r).crear();
    contenido.setAlignment(Pos.CENTER);
    return contenido;
}
    return new VBox(new Label(nombre));
}       

    public static void main(String[] args) {
        launch(args);
        
    }
}