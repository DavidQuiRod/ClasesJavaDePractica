package org.example;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.python.antlr.ast.Str;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.StringTokenizer;
import java.util.regex.Pattern;

public class ajustadorDeCadenaDeTexto {

    public static void main(String[] args) throws IOException, InvalidFormatException {
        String busquedaTexto = "\n" +
                "\n" +
                "[2025/02/28 11:13:43] Proveedor: 18534, CTC0308289T0, CONSORCIO TV CABLE SA DE CV\n" +
                "[2025/02/28 11:13:44] Servicio: 101412522, TV Cable MON\n" +
                "[2025/02/28 11:13:45] Factura creada exitosamente: 117216\n" +
                "\n" +
                "\n" +
                "\n" +
                "\n" +
                "[2025/02/28 11:13:46] Proveedor: 18534, CTC0308289T0, CONSORCIO TV CABLE SA DE CV\n" +
                "[2025/02/28 11:13:46] Servicio: 101483890, TV Cable II MON\n" +
                "[2025/02/28 11:13:46] Factura creada exitosamente: 117217\n" +
                "\n" +
                "\n" +
                "\n" +
                "\n" +
                "[2025/02/28 11:13:47] Proveedor: 42988, MEG060608LQ6, MEGUESA SA DE CV \n" +
                "[2025/02/28 11:13:48] Servicio: 101654994, Jardines de Juan Pablo\n" +
                "[2025/02/28 11:13:48] Factura creada exitosamente: 117218";
        String pruebaDeBusquedaDeTexto = "\n" +
                "\n" +
                "[2025/02/28 15:45:41] Proveedor: 193715, EIN0901099K7, ENLACES INTELIGENTES SA DE CV\n" +
                "[2025/02/28 15:45:41] Servicio: 101289499, Prepago Tarjeta Feria\n" +
                "[2025/02/28 15:45:43] Factura creada exitosamente: 31839\n" +
                "\n";
        String cadena = pruebaDeBusquedaDeTexto.replaceAll("[^0-9]", "");
        String textoN = busquedaTexto.replaceAll("[^0-9]","");
        System.out.println(cadena.substring(65, 70));
        int texN=textoN.length();
        System.out.println("Numero total "+texN);
        System.out.println(textoN);
        if(textoN.contains("117")){
            System.out.println(textoN.substring(64,70));
        }
        //    System.out.println(cadena.length());
  /*      for( int i=5; i>0;i-- ){
            char letra= cadena.charAt(cadena.length()-i);
            System.out.println(letra);
        }*/
        //char letra= cadena.charAt(cadena.length()-5);
        //System.out.println("Resultado de letra "+ letra);
        //ArrayList<String> theData = new ArrayList<>();
        // ArrayList<String> datosNuevos=new ArrayList<>();


       /* theData.addAll(theData);
        for (int i=0; i<theData.size(); i++){
            if(theData.get(i).equals(find)){
                System.out.println("Palabra encontrada "+ theData.get(i));
            }
            else{
             System.out.println("La palabra no es" + theData.get(i));
            }
        }*/
    }
}
