package org.example;

import org.json.JSONObject;

import javax.xml.validation.Validator;
import java.io.FileReader;
import java.io.IOException;
import java.lang.invoke.VarHandle;

public class ExtractorDeDatosJsonFile {
    public static void main(String [] args){
        System.out.println(RegresarValor("URL","datos"));
        System.out.println("El nombre de la persona es: "+ RegresarValor("Nombre","datos"));
        System.out.println("El apellido de la persona es: "+ RegresarValor("Apellido","datos"));
        System.out.println("La edad de la persona es: "+ RegresarValor("Edad","datos"));

    }
    public static String RegresarValor(String dato, String nombreArchivo){
        String valorObtenidoDelArchivoJson="";
        try {
            // Lee el archivo JSON
            String path=System.getProperty("user.dir");
            //System.out.println(path); descomentar en caso de que no este trallendo bien el directorio
            FileReader reader = new FileReader(path+"\\src\\main\\java\\org\\example\\"+nombreArchivo+".json");
            StringBuilder sb = new StringBuilder();
            int i;
            while ((i = reader.read()) != -1) {
                sb.append((char) i);
            }
            reader.close();
            String jsonString = sb.toString();
            // Parsear el JSON
            JSONObject jsonObject = new JSONObject(jsonString);
            // Extraer el valor
            valorObtenidoDelArchivoJson = jsonObject.getString(dato);
            if(!(valorObtenidoDelArchivoJson instanceof String)) {
                    valorObtenidoDelArchivoJson = String.valueOf(jsonObject.getInt(dato));
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo JSON: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error al parsear el JSON o extraer el valor: " + e.getMessage());
        }
        // Imprimir el valor
        //System.out.println("Valor obtenido " + valorObtenidoDelArchivoJson); //Imprimimos el valor obtenido del json
        return valorObtenidoDelArchivoJson;
    }
}
