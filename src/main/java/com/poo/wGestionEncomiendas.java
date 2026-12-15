package com.poo;
//integrantes cristobal cisterna y enzo paulone

import com.poo.sistema.encomienda;
import com.poo.sistema.gestionEncomiendas;
import com.poo.sistema.registro;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class wGestionEncomiendas {
    private registro r;
    private Label lista;
    private ComboBox<String> comboEncomienda;
    private Label mensaje;

    public wGestionEncomiendas(registro datos){
        r=datos;
    }

    public VBox crear(){
        lista=new Label();
        comboEncomienda=new ComboBox<>();
        comboEncomienda.setPromptText("seleccione una encomienda");
        mensaje=new Label();
        Button cancelar=new Button("cancelar encomienda");

        actualizar();

        cancelar.setOnAction(event->{cancelarEncomienda();});

        Label titulo=new Label("gestion de encomiendas");
        Label LEncomienda=new Label("seleccione la encomienda a cancelar");

        return new VBox(10,titulo,lista,LEncomienda,comboEncomienda,cancelar,mensaje);
    }

    private String txEncomienda(int i){
        encomienda e=r.getEncomiendas().get(i);
        return (i+1)+") "+e.getVuelo().getDestino().getNombre()+"/"+e.getVuelo().getFecha()+"/"+e.getVuelo().getHora()+", "+e.getKg()+" kg, "+e.getCliente().getRut()+", "+e.getCliente().getNombre();
    }

    private void cancelarEncomienda(){
        mensaje.setText("seleccione una encomienda");
        for(int i=0;i<r.getEncomiendas().size();i++){
            if(txEncomienda(i).equals(comboEncomienda.getValue())){
                if(gestionEncomiendas.cancelar(r,i)){
                    mensaje.setText("encomienda cancelada");
                }
                else{
                    mensaje.setText("no se pudo cancelar la encomienda");
                }
                actualizar();
                return;
            }
        }
    }

    private void actualizar(){
        String tx="";
        comboEncomienda.getItems().clear();
        comboEncomienda.setValue(null); //borro la seleccion porque la lista cambia al cancelar
        for(int i=0;i<r.getEncomiendas().size();i++){
            tx=tx+txEncomienda(i)+"\n";
            comboEncomienda.getItems().add(txEncomienda(i));
        }
        if(tx.equals("")){
            tx="no hay encomiendas enviadas";
        }
        lista.setText(tx);
    }
}
