package org.example;

import org.python.antlr.ast.Return;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class ConvertidorDeFechas {
    public static void main(String[] args) {
        String fecha = "02-JAN-2024";
        String fechaAcortada = fecha.replaceAll("[^a-z, A-Z]", "");
        System.out.println("Ejemplo: " + fechaAcortada);
        String[] MesesEspañol = {"ENE", "FEB", "MAR", "ABR", "MAY", "JUN", "JUL", "AGO", "SEP", "OCT", "NOV", "DIC"};
        String[] MesesING = {"JAN", "APR", "AUG", "DEC"};
        for (String mesesEsp : Arrays.asList(MesesEspañol)) {
            if (mesesEsp.equals(fechaAcortada)) {
                try {
                    SimpleDateFormat inputFormat = new SimpleDateFormat("dd-MMM-yyyy", new Locale("es", "ES"));
                    SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy/MM/dd", new Locale("es", "ES"));
                    Date date = inputFormat.parse(fecha);
                    System.out.println("Fecha que es: " + outputFormat.format(date));
                } catch (Exception e) {
                    // TODO: handle exception
                    e.printStackTrace();
                    System.out.println("Error en español");
                }
            }
        }
        for (String mesesIng : Arrays.asList(MesesING)) {
            if (mesesIng.equals(fechaAcortada)) {
                try {
                    SimpleDateFormat inputFormat = new SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH);
                    SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy/MM/dd", Locale.ENGLISH);
                    Date date = inputFormat.parse(fecha);
                    System.out.println("The date is : " + outputFormat.format(date));
                } catch (Exception e) {
                    // TODO: handle exception
                    e.printStackTrace();
                    System.out.println("Error en ingles");
                }
            }
        }

/*        Date fecha = new Date();

        // Formato en español
        SimpleDateFormat formato = new SimpleDateFormat("dd 'de' MMMM 'de' yyyy", new Locale("es", "ES"));
        String fechaEnEspañol = formato.format(fecha);
        System.out.println("Fecha en español: " + fechaEnEspañol);

        // Formato en inglés
        SimpleDateFormat formatoIngles = new SimpleDateFormat("MMMM dd, yyyy", Locale.ENGLISH);
        String fechaEnIngles = formatoIngles.format(fecha);
        System.out.println("Fecha en inglés: " + fechaEnIngles);*/


    }

}
