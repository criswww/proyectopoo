package com.poo;
//integrantes cristobal cisterna y enzo paulone

import com.poo.sistema.cliente;
import com.poo.sistema.registro;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class vistaClientes {
    private registro r;
    private Label listaC;
    private TextField rut;
    private TextField nombre;
    private ComboBox<Integer> vuelos;
    private CheckBox emergencia;
    private Label mensaje;

    public vistaClientes(registro datos){
        r=datos;
    }

    public VBox crear(){
        listaC=new Label();
        rut=new TextField();
        nombre=new TextField();
        vuelos=new ComboBox<>();
        for(int i=0;i<=50;i++){
            vuelos.getItems().add(i);
        }
        vuelos.setValue(0);
        emergencia=new CheckBox("personal de emergencia");
        mensaje=new Label();
        Button buscar=new Button("buscar por rut");
        Button guardar=new Button("Guardar");
        Button eliminar=new Button("eliminar");

        actListaC();
        
        buscar.setOnAction(event->{buscarCliente();});
        guardar.setOnAction(event->{guardarCliente();});
        eliminar.setOnAction(event->{delCliente();});

        Label titulo=new Label("clientes");
        Label LRut=new Label("rut");
        Label LNombre=new Label("nombre");
        Label LVuelos=new Label("vuelos");

        HBox btns=new HBox(10,buscar,guardar,eliminar);
        return new VBox(10,titulo,listaC,LRut,rut,LNombre,nombre,LVuelos,vuelos,emergencia,btns,mensaje); 
    }

    private void buscarCliente(){
       if(rut.getText().isEmpty()){
        mensaje.setText("ingrese el rut del cliente");
       }
       else{
            cliente c=r.buscarCliente(rut.getText());
            if(c==null){
                mensaje.setText("no se encuentra el rut digitado");
            }
            else{
                nombre.setText(c.getNombre());
                vuelos.setValue(c.getCantVuelos());
                emergencia.setSelected(c.isEmergencia());
                mensaje.setText("encontrado");
            }
        }
    }
    
    private void guardarCliente(){
        if(rut.getText().isEmpty()){ //consulta lo escrito en el campo del rut, si esta vacio se aplica el ciclo del if
            mensaje.setText("ingrese su rut");//si esta vacio se pide que se rellene
        }
        else if(nombre.getText().isEmpty()){ //se aplica la misma validacion del rut
            mensaje.setText("ingrese su nombre");
        }
        else{ 
            int cant=vuelos.getValue(); //el combo ya guarda el numero
            if(r.existeCliente(rut.getText())){
                r.editarCliente(rut.getText(),nombre.getText(),cant,emergencia.isSelected());
            }
            else{
                r.agregarCliente(new cliente(nombre.getText(),rut.getText(),cant,emergencia.isSelected()));
            }
            mensaje.setText("cliente guardado"); //cuando se guarda da aviso al usuario que quedo registrado
            actListaC(); //llama al metodo encargado de actualizar la lista de clientes
        }
    }

    private void delCliente(){
        if(rut.getText().isEmpty()){
            mensaje.setText("ingrese el rut del cliente");
        }
        else{
            if (r.eliminarCliente(rut.getText())){
                mensaje.setText("cliente eliminado");
                actListaC();
            }
            else if (r.existeCliente(rut.getText())){
                mensaje.setText("el cliente tiene un pasaje o una encomienda activa");
            }
            else{
            mensaje.setText("no se encuentra el cliente");
            } 
        }
    }

    
    private void actListaC(){
        String tx=""; //lo dejo en blanco solamente para sobreescribirlo despues
        for(cliente c:r.getClientes()){ //buscamos clientes en el registro de losa mismo recopilando sus datos
            tx=tx+c.getRut()+", "+c.getNombre()+", "+c.getCantVuelos(); //aqui reescribimos la varible tx de antes
            if(c.isEmergencia()){
                tx=tx+", emergencia"; //se verifica que el cliente sea personal de emergencia, si lo es, se le agrega ademas a la informacion anterior
            }        
            if (c.descuento()){ //se verifica el descuento al cliente si es que cumple el requisito
                tx=tx+", 10% de desc."; //se le agrega a la info
            }
            tx=tx+"\n";//le ponemos salto de linea para que los clientes salgan en lineas diferentes
        }
        listaC.setText(tx); //mostramos el resultado en pantalla
    }
}
