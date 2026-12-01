package com.poo.sistema;

import java.util.Date;

public class venta {
    private Date fecha;
    private String mPago; //metodo d pago
    private double descuento;
    private int total;

    public venta(Date fecha, String mPago, double descuento, int total){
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
