package org.example;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Cell;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException, InvalidFormatException {
        //Obetner el 0,6 value

        String text="XXFC-Informe Antigüedad Por Cobrador XML";
        System.out.println(text);
        nuevoExcelData archivo = new nuevoExcelData();
        archivo.leerArchivo();

   }
}