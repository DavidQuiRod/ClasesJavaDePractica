package org.example;

import java.util.ArrayList;
import java.util.List;

public class puntosDecimales {
    public static void main(String[] args){
        String[] arregloOriginal = {};
        for (String  valores: arregloOriginal){
            if(valores.length()<7){
                System.out.println("Valore del arreglo " + valores);
            }
            else {
                System.out.println("Valor mayor a 5 "+ valores);
            }
        }
    }

}
