package org.example;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.IOException;
import java.util.ArrayList;

public class numTotalDeArreglo {
    public static void main(String[] args) throws IOException, InvalidFormatException {
        ArrayList lista=new ArrayList<>();
        lista.add("1234");
        lista.add("412123");
        lista.add(4121124);
        lista.add(90391);
        lista.add(40021212);
        System.out.println("Numero total de registros en la lista "+lista.size());
        for (int i=0; i<lista.size(); i++){
            System.out.println("Valor de la primera ronda "+i+" Es "+lista.get(i));
        }
    }
}
