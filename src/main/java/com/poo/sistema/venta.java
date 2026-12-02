package com.poo.sistema;
//integrantes cristobal cisterna y enzo paulone

public class venta {
    private String fecha;
    private String mPago; //metodo d pago
    private double descuento;
    private int total;

    public venta(String fecha, String mPago, double descuento){
        this.fecha=fecha;
        this.mPago=mPago;
        this.descuento=descuento;
    }
    
    public String getFecha(){
        return fecha;
    }

    public String getMPago(){
        return mPago;
    }

    public double getDescuento(){
        return descuento;
    }

    public int getTotal(){
        return total;
    }

    public int totalV(int precio){
        total=(int)(precio-precio*descuento/100);
        return total;
    }
}
