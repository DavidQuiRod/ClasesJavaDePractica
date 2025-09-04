package org.example;

import javax.swing.*;
import java.time.format.SignStyle;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class estractorString {

    public static void main(String[] args) {
        ArrayList<String> lista = new ArrayList<>();
        ArrayList<String> newLista=new ArrayList<>();
        lista.add("3357362.1");
        lista.add("3357362.2");
        lista.add("3357364.1");
        lista.add("3357364.2");
        lista= (ArrayList<String>) lista.stream().distinct().collect(Collectors.toList());
        //lista.forEach(System.out::println);

        for ( String x: lista){
            System.out.println(x.substring(0,7));
            newLista.add(x.substring(0,7));
        }
        System.out.println("Hola "+ newLista);
        newLista =(ArrayList<String>) newLista.stream().distinct().collect(Collectors.toList());
        for(int i=0; i<newLista.size();i++){
            String q1="select ct_reference, TRX_NUMBER from apps.RA_CUSTOMER_TRX_ALL \n" +
                    "where ct_reference = '";
            String q2="';";
            System.out.println(q1+newLista.get(i)+q2);
        }
    }
}
