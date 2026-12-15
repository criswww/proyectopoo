
package com.poo;
//integrantes cristobal cisterna y enzo paulone

import com.poo.sistema.registro;
import com.poo.sistema.venta;
import com.poo.sistema.pasaje;
import com.poo.sistema.encomienda;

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
            tx=tx+v.getFecha()+" / "+detalle(v)+" / "+v.getMPago()+" / "+v.getDescuento()+"% / $"+v.getTotal()+"\n";
            total=total+v.getTotal();
        }

        if(r.getVentas().isEmpty()){
            tx="no hay ventas registradas";
        }

        lista.setText(tx);

        Label totalVentas=new Label("total ventas: $"+total);

        return new VBox(10,titulo,lista,totalVentas);
    }

    private String detalle(venta v){
        for(pasaje p:r.getPasajes()){
            if(p.getVenta()==v){ //busco el pasaje que se pago con esta venta
                return "pasaje "+p.getVuelo().getDestino().getNombre()+" / "+p.getCliente().getRut()+" / asiento "+p.getAsiento().getNum();
            }
        }
        for(encomienda e:r.getEncomiendas()){
            if(e.getVenta()==v){
                return "encomienda "+e.getVuelo().getDestino().getNombre()+" / "+e.getCliente().getRut()+" / "+e.getKg()+" kg";
            }
        }
        return "venta";
    }
}
