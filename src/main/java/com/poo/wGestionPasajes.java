package com.poo;
//integrantes cristobal cisterna y enzo paulone

import com.poo.sistema.gestionPasajes;
import com.poo.sistema.pasaje;
import com.poo.sistema.registro;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class wGestionPasajes {
    private registro r;
    private Label lista;
    private ComboBox<String> comboPasaje;
    private Label mensaje;

    public wGestionPasajes(registro datos){
        r=datos;
    }

    public VBox crear(){
        lista=new Label();
        comboPasaje=new ComboBox<>();
        comboPasaje.setPromptText("seleccione un pasaje");
        mensaje=new Label();
        Button cancelar=new Button("cancelar pasaje");

        actualizar();

        cancelar.setOnAction(event->{cancelarPasaje();});

        Label titulo=new Label("gestion de pasajes");
        Label LPasaje=new Label("seleccione el pasaje a cancelar");

        return new VBox(10,titulo,lista,LPasaje,comboPasaje,cancelar,mensaje);
    }

    private String txPasaje(int i){
        pasaje p=r.getPasajes().get(i);
        return (i+1)+") "+p.getVuelo().getDestino().getNombre()+"/"+p.getVuelo().getFecha()+"/"+p.getVuelo().getHora()+", asiento "+p.getAsiento().getNum()+", "+p.getCliente().getRut()+", "+p.getCliente().getNombre();
    }

    private void cancelarPasaje(){
        mensaje.setText("seleccione un pasaje");
        for(int i=0;i<r.getPasajes().size();i++){
            if(txPasaje(i).equals(comboPasaje.getValue())){
                if(gestionPasajes.cancelar(r,i)){
                    mensaje.setText("pasaje cancelado");
                }
                else{
                    mensaje.setText("no se pudo cancelar el pasaje");
                }
                actualizar();
                return;
            }
        }
    }

    private void actualizar(){
        String tx="";
        comboPasaje.getItems().clear();
        comboPasaje.setValue(null); //borro la seleccion porque la lista cambia al cancelar
        for(int i=0;i<r.getPasajes().size();i++){
            tx=tx+txPasaje(i)+"\n";
            comboPasaje.getItems().add(txPasaje(i));
        }
        if(tx.equals("")){
            tx="no hay pasajes vendidos";
        }
        lista.setText(tx);
    }
}
