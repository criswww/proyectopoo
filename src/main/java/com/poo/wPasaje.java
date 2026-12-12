package com.poo;
//integrantes cristobal cisterna y enzo paulone

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.ArrayList;

import com.poo.sistema.asiento;
import com.poo.sistema.asistente;
import com.poo.sistema.cliente;
import com.poo.sistema.descuentos;
import com.poo.sistema.destino;
import com.poo.sistema.infoVuelos;
import com.poo.sistema.registro;
import com.poo.sistema.ventaPasajes;
import com.poo.sistema.vuelo;

public class wPasaje {

    public VBox crear(registro r,String usuario,String perfil){
        
        TextField rut=new TextField();
        TextField nombre=new TextField();
        TextField mPago=new TextField();

        Label precio=new Label("seleccione un vuelo");
        Label mensaje=new Label();

        ComboBox<String> comboVuelo=new ComboBox<>();
        ComboBox<String> comboAsiento=new ComboBox<>();

        Button confirmar=new Button("confirmar compra");

        for(vuelo v:r.getVuelos()){
            String info=v.getDestino().getNombre()+"/"+v.getFecha()+"/"+v.getHora();
            comboVuelo.getItems().add(info);
        }

        comboVuelo.setOnAction(event->{
            vuelo v=buscarVuelo(r,comboVuelo.getValue());
            if(v!=null){
                cliente cSeleccionado=null;

for(cliente c:r.getClientes()){
    if(c.getRut().equals(rut.getText())){
        cSeleccionado=c;
    }
}

if(cSeleccionado==null){
    cSeleccionado=new cliente(nombre.getText(),rut.getText(),0,false);
}

int total=descuentos.cotizarPasaje(v,cSeleccionado,r.getDescGerente());

precio.setText("$"+total);
                llenarAsientos(v,comboAsiento);
            }
        });
    
    
    rut.textProperty().addListener((obs, anterior, nuevo)->{
    vuelo v=buscarVuelo(r,comboVuelo.getValue());

    if(v!=null){
        cliente cSeleccionado=null;

        for(cliente c:r.getClientes()){
            if(c.getRut().equals(rut.getText())){
                cSeleccionado=c;
            }
        }

        if(cSeleccionado==null){
            cSeleccionado=new cliente(nombre.getText(),rut.getText(),0,false);
        }

        int total=descuentos.cotizarPasaje(v,cSeleccionado,r.getDescGerente());

        precio.setText("$"+total);
    }
});
        confirmar.setOnAction(event->{
            if (rut.getText().isEmpty()){
            mensaje.setText("ingrese su rut");
            }

            else if (nombre.getText().isEmpty()){
                mensaje.setText("ingrese su nombre");
            }

            else if(comboVuelo.getValue()==null){
                mensaje.setText("seleccione un vuelo");
            }

            else if(comboAsiento.getValue()==null){
            mensaje.setText("seleccione un asiento");
            }

            else if(mPago.getText().isEmpty()){
            mensaje.setText("ingrese su medio de pago");
            }
            else{
                vuelo vSeleccionado=buscarVuelo(r,comboVuelo.getValue());
                cliente cSeleccionado=null;
                for(cliente c:r.getClientes()){
                    if(c.getRut().equals(rut.getText())){
                        cSeleccionado=c;
                    }
                }
                if(cSeleccionado==null){
                    cSeleccionado=new cliente(nombre.getText(),rut.getText(), 0, false);
                }

                int numAsiento=0;
                for(asiento a:vSeleccionado.getAsientos()){
                    if((a.getNum()+"").equals(comboAsiento.getValue())){
                        numAsiento=a.getNum();
                    }
                }

                asistente asis=new asistente(usuario, "", usuario);
                boolean resultado=ventaPasajes.vender(r, asis, vSeleccionado, cSeleccionado, numAsiento, LocalDate.now()+"", mPago.getText(),r.getDescGerente());
                
                if(resultado){
                    mensaje.setText("pasaje comprado correctamente");
                    llenarAsientos(vSeleccionado,comboAsiento);
                }
                else{
                    mensaje.setText("error al comprar el pasaje");
                }
            }
        });

        GridPane grid=new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(new Label("rut cliente: "),0,0);
        grid.add(rut,1,0);
        grid.add(new Label("nombre cliente: "),0,1);
        grid.add(nombre,1,1);
        grid.add(new Label("vuelo: "),0,2);
        grid.add(comboVuelo,1,2);
        grid.add(new Label("asiento: "),0,3);
        grid.add(comboAsiento,1,3);
        grid.add(new Label("precio: "),0,4);
        grid.add(precio,1,4);
        grid.add(new Label("metodo de pago: "),0,5);
        grid.add(mPago,1,5);
        grid.add(confirmar,1,6);
        grid.add(mensaje,1,7);

        return new VBox(grid);
    }
    
    private String txVuelo(vuelo v){
                return v.getDestino().getNombre()+"/"+v.getFecha()+"/"+v.getHora();
    }

    private vuelo buscarVuelo(registro r,String tx){
        for(vuelo v:r.getVuelos()){
            if(txVuelo(v).equals(tx)){
                return v;
            }
        }
        return null;
    }

    private void llenarAsientos(vuelo v,ComboBox<String> combo){
        combo.getItems().clear();
        for(asiento a:v.getAsientos()){
            if(a.isDisp()){
                combo.getItems().add(a.getNum()+"");
            }
        }
    }
      
    
}
