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
    private ComboBox<String> vuelos;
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
            vuelos.getItems().add(i+"");
        }
        vuelos.setValue("0");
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
            mensaje.setText("no se encuentra el rut digitado");

            for(cliente c:r.getClientes()){
                if(c.getRut().equals(rut.getText())){
                    nombre.setText(c.getNombre());
                    vuelos.setValue(c.getCantVuelos()+"");
                    emergencia.setSelected(c.isEmergencia());
                    mensaje.setText("encontrado");
                }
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
            qCliente(rut.getText()); //llamamos a este metodo antes de y sirve para guardar/editar los datos de los clientes si es que ya existen borrando sus datos anteriores
            int cant=0; //en esta variable ira la cantidad de vuelos del cliente
            for(int i=0;i<=50;i++){  //la idea de este for es para igualar el numero seleccionado en la combobox. como el valor de la CBx es string, con este for lo 
                if((i+"").equals(vuelos.getValue())){ //se evalua con el equal el numero de i y si coincide (al irse sumando llegara al valor deseado) con el texto de la CBx
                    cant=i; //guardamos el numero en cant para asi pasar de string a int
                }
            }
            r.agregarCliente(new cliente(nombre.getText(),rut.getText(), cant, emergencia.isSelected())); //aqui se guarda el cliente en el registro tomando los datos ingresados en cada campo
            mensaje.setText("cliente guardado"); //cuando se guarda da aviso al usuario que quedo registrado
            actListaC(); //llama al metodo encargado de actualizar la lista de clientes
        }
    }

    private void delCliente(){
        if(rut.getText().isEmpty()){
            mensaje.setText("ingrese el rut del cliente");
        }
        else{
            boolean encontrado=false;
            for(cliente c:r.getClientes()){
                if(c.getRut().equals(rut.getText())){
                    encontrado=true;
                }
            }

            if (encontrado){
                qCliente(rut.getText());
                mensaje.setText("cliente eliminado");
                actListaC();
            }
            else{
            mensaje.setText("no se encuentra el cliente");
            } 
        }
    }

    private void qCliente(String rutS){
        for (int i=0; i<r.getClientes().size();i++){ //busc
            if(r.getClientes().get(i).getRut().equals(rutS)){
                r.getClientes().remove(i);
                return;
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
