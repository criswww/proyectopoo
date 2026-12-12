
package com.poo;
//integrantes cristobal cisterna y enzo paulone

import com.poo.sistema.registro;
import com.poo.sistema.venta;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class vistaVentas {
    private registro r;

    public vistaVentas(registro datos){
        r=datos;
    }

    public VBox crear(){
        Label titulo=new Label("ventas");
        Label lista=new Label();

        String tx="";
        int total=0;

        for(venta v:r.getVentas()){
            tx=tx+v.getFecha()+", "+v.getMPago()+", descuento: "+v.getDescuento()+"%, $"+v.getTotal()+"\n";
            total=total+v.getTotal();
        }

        if(r.getVentas().isEmpty()){
            tx="no hay ventas registradas";
        }

        lista.setText(tx);

        Label totalVentas=new Label("total ventas: $"+total);

        return new VBox(10,titulo,lista,totalVentas);
    }
}
