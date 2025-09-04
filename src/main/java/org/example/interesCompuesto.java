package org.example;

public class interesCompuesto {
    public static void main(String[] args){
        int valor=100000;
        int value=0;
        double interes=1.085;
        double operacion=valor*interes;
        for(int i=0; i<20; i++){
            operacion*=interes;
        }

        System.out.println("Valor final es igual a: "+ operacion);
    }
}

/*
*
*
* */
