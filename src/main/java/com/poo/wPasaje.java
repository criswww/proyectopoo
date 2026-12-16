package com.poo;
//integrantes cristobal cisterna y enzo paulone

import java.time.LocalDate;
import com.poo.sistema.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class wPasaje {
    public VBox crear(registro r, String usuario, String perfil){
        TextField rut=new TextField();
        TextField nombre=new TextField();
        ComboBox<String> mPago=new ComboBox<>();
        mPago.getItems().addAll("efectivo","debito","credito","transferencia");
        Label precio=new Label();
        Label mensaje=new Label();

        ComboBox<String> comboVuelo=new ComboBox<>();
        ComboBox<Integer> comboAsiento=new ComboBox<>();
        for(int i=0;i<r.getVuelos().size();i++){
            comboVuelo.getItems().add(txVuelo(r.getVuelos().get(i),i)); //el numero distingue vuelos del mismo dia y hora
        }

        comboVuelo.setOnAction(event->{
            vuelo v=buscarVuelo(r,comboVuelo.getValue());
            comboAsiento.setValue(null);
            llenarAsientos(v,comboAsiento);
            precio.setText("");
        });

        Button cotizar=new Button("calcular precio");
        cotizar.setOnAction(event->{
            vuelo v=buscarVuelo(r,comboVuelo.getValue());
            Integer num=comboAsiento.getValue();
            if(v==null){
                mensaje.setText("seleccione un vuelo");
            }
            else if(num==null){
                mensaje.setText("seleccione un asiento");
            }
            else{
                cliente c=buscarCliente(r,rut.getText(),nombre.getText());
                precio.setText("$"+descuentos.cotizarPasaje(r,v,c));
                mensaje.setText("");
            }
        });

        Button confirmar=new Button("confirmar compra");
        confirmar.setOnAction(event->{
            vuelo v=buscarVuelo(r,comboVuelo.getValue());
            Integer num=comboAsiento.getValue();
            if(rut.getText().isEmpty()){
                mensaje.setText("ingrese el rut");
            }
            else if(nombre.getText().isEmpty()){
                mensaje.setText("ingrese el nombre");
            }
            else if(v==null){
                mensaje.setText("seleccione un vuelo");
            }
            else if(num==null){
                mensaje.setText("seleccione un asiento");
            }
            else if(mPago.getValue()==null){
                mensaje.setText("seleccione el medio de pago");
            }
            else{
                cliente c=buscarCliente(r,rut.getText(),nombre.getText());
                String total="$"+descuentos.cotizarPasaje(r,v,c);
                if(!total.equals(precio.getText())){
                    precio.setText(total); //muestro lo que se va a cobrar antes de confirmar
                    mensaje.setText("revise el total y vuelva a confirmar");
                }
                else{
                    asistente asis=new asistente(usuario,"",usuario);
                    if(ventaPasajes.vender(r,asis,v,c,num,LocalDate.now()+"",mPago.getValue())){
                        mensaje.setText("pasaje comprado por "+total);
                        comboAsiento.setValue(null);
                        llenarAsientos(v,comboAsiento);
                        precio.setText("");
                    }
                    else{
                        mensaje.setText("revise si el rut ya tiene pasaje en este vuelo o si el asiento esta ocupado");
                    }
                }
            }
        });

        GridPane grid=new GridPane(); //aca dejo los nombres a la izquierda y los campos al lado
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(new Label("rut cliente"),0,0);
        grid.add(rut,1,0);
        grid.add(new Label("nombre cliente"),0,1);
        grid.add(nombre,1,1);
        grid.add(new Label("vuelo"),0,2);
        grid.add(comboVuelo,1,2);
        grid.add(new Label("asiento"),0,3);
        grid.add(comboAsiento,1,3);
        grid.add(new Label("precio total"),0,4);
        grid.add(precio,1,4);
        grid.add(new Label("medio de pago"),0,5);
        grid.add(mPago,1,5);
        grid.add(new HBox(10,cotizar,confirmar),1,6);
        return new VBox(10,new Label("reserva de pasaje"),grid,mensaje);
    }

    private cliente buscarCliente(registro r, String rut, String nombre){
        cliente c=r.buscarCliente(rut);
        if(c==null){
            c=new cliente(nombre,rut,0,false); //se guarda recien si se hace la venta
        }
        return c;
    }

    private String txVuelo(vuelo v, int i){
        return (i+1)+") "+v.getDestino().getNombre()+" / "+v.getFecha()+" / "+v.getHora();
    }

    private vuelo buscarVuelo(registro r, String tx){
        for(int i=0;i<r.getVuelos().size();i++){
            vuelo v=r.getVuelos().get(i);
            if(txVuelo(v,i).equals(tx)){
                return v;
            }
        }
        return null;
    }

    private void llenarAsientos(vuelo v, ComboBox<Integer> combo){
        combo.getItems().clear(); //borro las opciones del vuelo anterior
        if(v==null){
            return;
        }
        for(asiento a:v.getAsientos()){
            if(a.isDisp()){
                combo.getItems().add(a.getNum());
            }
        }
    }
}
