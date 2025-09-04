package org.example;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.tulskiy.keymaster.x11.X11;
import org.apache.commons.io.FilenameUtils;
import org.apache.poi.hssf.OldExcelFormatException;
import org.apache.poi.hssf.extractor.OldExcelExtractor;
import org.apache.poi.hssf.usermodel.HSSFName;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class nuevoExcelData {

    public void leerArchivo() throws IOException, InvalidFormatException {
        ArrayList<String> celdasVacias = new ArrayList<>();
        String path = "C:\\Users\\2000138636\\Downloads\\XXFC___Reporte_de_Fac__Venta_p_290125David.xls";
        String path2 = "C:\\Users\\2000138636\\OneDrive - Hexaware Technologies\\Docs\\XXFC_Reporte_para_Pago_de_Serv_040225 (1).xls";
        File file = new File(path);
        FileInputStream archivo = new FileInputStream(path);
        String extension = FilenameUtils.getExtension(file.getName());
        Iterator<Row> rows = null;
        if (extension.equals("xlsx")) {
            XSSFWorkbook wb = new XSSFWorkbook(file);
            XSSFSheet sheet = wb.getSheet("Sheet1");
            rows = sheet.rowIterator();
        } else if (extension.equals("xls")) {
            HSSFWorkbook workbookNe=new HSSFWorkbook(new FileInputStream(path));
            int n=workbookNe.getNumberOfSheets();
            System.out.println("numero de "+ n);
            /*OldExcelExtractor oldwb= new OldExcelExtractor(file);
            oldwb.getText();*/
        }
        List<Row> list = getRows(rows);//guarda las filas en una lista
        System.out.println("Numero de rows = " + list.size());
        for (int i = 0; i < list.size(); i++) {
            String res = value(list, i, 0);
            if (res != null && !res.equals("")) {
                System.out.println(res);

            } else {
                String resultadoNegativo = "La fila " + i + " junto con la columna 0 se encuentra vacia";
                celdasVacias.add(resultadoNegativo);
            }
        }
        System.out.println("El numero de celdas que venian vacias es " + celdasVacias.size());
    }

    public List<Row> getRows(Iterator<Row> rows) {
        XSSFRow row;
        List<Row> list = new ArrayList<>();
        while (rows.hasNext()) {
            row = (XSSFRow) rows.next();
            list.add(row);
        }
        return list;
    }

    public String value(List<Row> rows, int numRow, int numColumn) {
        String result = "";
        Row row = rows.get(numRow);//obtiene la fila especifica
        if (row != null) {
            var cells = row.cellIterator();
            while (cells.hasNext()) {
                XSSFCell cel = (XSSFCell) cells.next();
                if (cel.getColumnIndex() == numColumn) {//obtiene la celda especifica
                    if (cel.getCellType() != CellType.NUMERIC) { //si el valor es numerico
                        result = cel.getStringCellValue();
                    } else {
                        int num = (int) cel.getNumericCellValue();
                        result = Integer.toString(num);
                    }
                }
            }
        }
        return result;
    }
}


