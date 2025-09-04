package org.example;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.sql.ResultSetMetaData;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.*;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;

public class lectorDocumentosXls {
    public static void main(String[] args) throws IOException, InvalidFormatException {
        String path=System.getProperty("user.home");
        String ruta="\\Downloads\\";
        String nombreArchivo="XXFC___Reporte_de_Fac__Venta_p_240125"+".xls";
        String rutaCompletaArchivo=path+ruta+nombreArchivo;
        //System.out.println(rutaCompletaArchivo);
        //File f=new File(rutaCompletaArchivo);
        //XSSFWorkbook wb= new XSSFWorkbook();
        validarDescarga();
        validarDatos();


    }
    public static Boolean validarDescarga() {
        Boolean exist = false;
        String pathYourSystem = System.getProperty("user.home") + "\\Downloads\\XXFC___Reporte_de_Fac__Venta_p_240125.xls";
        File f = new File(pathYourSystem);
        if (f.exists()) {
            exist = true;
            System.out.println("El documento si existe");
        }
        else {
            System.out.println("Revisa tu ruta o nombre del archivo ya que no se encontro");
        }

        return exist;
    }
    public static void validarDatos() throws IOException, InvalidFormatException {
        String pathYourSystem = System.getProperty("user.home") + "\\Downloads\\XXFC___Reporte_de_Fac__Venta_p_240125.xls";
        File fichero = new File(pathYourSystem);
        FileInputStream inputStream = new FileInputStream(pathYourSystem);
        Workbook workbook = new XSSFWorkbook(new File(pathYourSystem));
        Sheet firstSheet = workbook.getSheetAt(0);

        String cellFolio = datoCelda(firstSheet, 0, 0);
        //testCase.addScreenShotCurrentStep(u, "validarDatos");
        System.out.println(cellFolio);
        inputStream.close();

/*        if (correct == true) {
            if (fichero.delete())
                System.out.println("El archivo ha sido borrado satisfactoriamente");
            else
                System.out.println("El archivo no puede ser borrado");
        }
*/
    }

    public static String datoCelda(Sheet sheet, int r, int c) {
        DataFormatter formatter = new DataFormatter();

        Cell celda = sheet.getRow(r).getCell(c);
        String contenidoCelda = formatter.formatCellValue(celda);
        //System.out.println("celda: -" + contenidoCelda + "-");

        return contenidoCelda;
    }
}
