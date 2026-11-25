package com.poo.sistema;

public class asiento {
    private int num;
    private boolean disp;//dispinibilidad del asiento, por eso es boolean

    public asiento(int num){
        this.num=num;
        this.disp=true; //true para marcalo como disponible altiro
    }

    public int getNum(){
        return num;
    }

    public boolean isDisp(){
        return disp;
    }

    public void libre(){
        this.disp=true;
    }

    public void ocupado(){
        this.disp=false;
    }
}
