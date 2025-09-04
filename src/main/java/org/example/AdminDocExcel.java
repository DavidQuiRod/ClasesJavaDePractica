package org.example;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.Properties;

import org.apache.poi.hssf.util.CellReference;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.xlsx4j.sml.Worksheet;

import static org.apache.poi.ss.util.CellUtil.getCell;
import static org.apache.poi.ss.util.CellUtil.getRow;

public class AdminDocExcel {

    String rutaArchivo;
    String hojaExcel;
    String nombreArchivoExcel;
    String celdaExcel;
    String datoExcel;

    Properties prop = new Properties();

    /**
     * Metodo que permite obtener el valor de las propiedades que se encuentra en el
     * archivo config.properties.
     *
     * @throws IOException
     */
    private void getProperties() throws IOException {
        String rutaArchivoConf=System.getProperty("user.dir")+"\\src\\main\\java\\config.properties";
        prop.load(Files.newInputStream(new File(rutaArchivoConf).toPath()));
        try {
            //InputStream entrada = new FileInputStream("Config.properties");

            //C:\Users\2000138636\Downloads\XXFC_Informe_Antigüedad_Por_C_310125Pruebas.xls
            rutaArchivo = prop.getProperty("rutaArchivo");
            hojaExcel = prop.getProperty("hojaArchivoExcel");
            celdaExcel = prop.getProperty("celdaArchivoExcel");
            if (rutaArchivo == null) {
                System.out.println("No se encuentra la propiedad rutaArchivo en el archivo de properties");
            }
        } catch (Exception e) {
            System.out.println(
                    "Excepcion controlada al intentar cargar la propiedad rutaArchivo del archivo de properties");
        }

    }

    /**
     * Funcion que obtiene la informacion de una celda especifica de un archivo de
     * Excel, no puede ser el resultado de una funcion
     *
     * @return
     * @throws IOException
     */
    public String objManagerFileExcel() throws IOException {
        getProperties();

        File carpeta = new File(rutaArchivo);
        if (carpeta.exists()) {
            nombreArchivoExcel = carpeta.getName();
            try  {

                        //"C:\Users\2000138636\Downloads\PruebaDa.xlsx"
            } catch (Exception e) {
                System.out.println("Error Controlado");

            }
        } else {
            System.out.println("No se encuentra ningun archivo en la ruta especificada");
        }
        // Retorna el dato que se encuentra en la celda.
        return datoExcel;
    }
}