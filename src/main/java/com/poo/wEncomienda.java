package com.poo;
import java.time.LocalDate;
import com.poo.sistema.asistente;
import com.poo.sistema.cliente;
import com.poo.sistema.registro;
import com.poo.sistema.ventaEncomiendas;
import com.poo.sistema.descuentos;
import com.poo.sistema.vuelo;
import javafx.scene.control.*;
import javafx.scene.layout.*;
public class wEncomienda {
    public VBox crear(registro r, String usuario, String perfil){

        TextField rut=new TextField();
        TextField nombre=new TextField();
        TextField mPago=new TextField();

        Label info=new Label("seleccione un vuelo");
        Label mensaje=new Label();

        ComboBox<String> comboVuelo=new ComboBox<>();
        ComboBox<String> comboKg=new ComboBox<>();
        for(int i=1;i<=100;i++){
            comboKg.getItems().add(i+"");
        }
        comboKg.setValue("1");

        Button confirmar=new Button("confirmar envio");

        for(vuelo v:r.getVuelos()){
            comboVuelo.getItems().add(textoVuelo(v));
        }

        Runnable actualizarPrecio=()->{
    vuelo v=buscarVuelo(r,comboVuelo.getValue());

    if(v!=null && comboKg.getValue()!=null){
        cliente cSeleccionado=null;

        for(cliente c:r.getClientes()){
            if(c.getRut().equals(rut.getText())){
                cSeleccionado=c;
            }
        }

        if(cSeleccionado==null){
            cSeleccionado=new cliente(nombre.getText(),rut.getText(),0,false);
        }

        int kg=Integer.parseInt(comboKg.getValue());

        int total=descuentos.cotizarEncomienda(v,cSeleccionado,kg,r.getDescGerente());

        info.setText("total: $"+total+" / carga disponible: "+v.cargaDisp()+" kg");
    }
};

comboVuelo.setOnAction(event->actualizarPrecio.run());

comboKg.setOnAction(event->actualizarPrecio.run());

rut.textProperty().addListener((obs,anterior,nuevo)->{
    actualizarPrecio.run();
});

        confirmar.setOnAction(event->{
            if(rut.getText().isEmpty()){
                mensaje.setText("ingrese su rut");
            }
            else if(nombre.getText().isEmpty()){
                mensaje.setText("ingrese su nombre");
            }
            else if(comboVuelo.getValue()==null){
                mensaje.setText("seleccione un vuelo");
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
                    cSeleccionado=new cliente(nombre.getText(),rut.getText(),0,false);
                }
                int kg=0;
                for(int i=1;i<=100;i++){
                    if((i+"").equals(comboKg.getValue())){
                        kg=i;
                    }
                }

                asistente asis=new asistente(usuario,"", usuario);
                boolean resultado=ventaEncomiendas.vender(r, asis, vSeleccionado,cSeleccionado, kg, LocalDate.now()+"",mPago.getText(),r.getDescGerente());

                if(resultado){
                    mensaje.setText("encomienda registrado correctamente");
                actualizarPrecio.run();
                }
                else{
                    mensaje.setText("no se pudo registrar el envio, revise la carga disponible");
                }
            }
        });

        GridPane grid=new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(new Label("rut cliente: "), 0, 0);
        grid.add(rut,1,0);
        grid.add(new Label("nombre cliente: "),0,1);
        grid.add(nombre,1,1);
        grid.add(new Label("vuelo: "),0,2);
        grid.add(comboVuelo,1,2);
        grid.add(new Label("peso en kg"),0,3);
        grid.add(comboKg,1,3);
        grid.add(new Label("tarifa y carga: "),0,4);
        grid.add(info,1,4);
        grid.add(new Label("medio de pago:"),0,5);
        grid.add(mPago,1,5);
        grid.add(confirmar,1,6);
        grid.add(mensaje,1,7);

        return new VBox(grid);
    }

    private String textoVuelo(vuelo v){
        return v.getDestino().getNombre()+"/"+v.getHora();
    }

    private vuelo buscarVuelo(registro r,String texto){
        for(vuelo v:r.getVuelos()){
            if(textoVuelo(v).equals(texto)){
                return v;
            }
        }
        return null;
    }
}
