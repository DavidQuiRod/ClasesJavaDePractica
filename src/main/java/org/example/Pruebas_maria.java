package org.example;

import modelo.BaseExecution;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.IOException;
import java.util.HashMap;

public class Pruebas_maria {
    public static void main(String[] args) throws IOException, InvalidFormatException {
        String etiqueta="Jardines de Juan Pablo";
        String texto= "Omitir elementos de navegación al contenido de página\n" +
            "Navegador\n" +
            "Logo Oracle\tMXOXXO-AR10MON-TRANSACCIONES\t\n" +
            "Página Inicial\n" +
            "Favoritos\n" +
            "Definiciones\n" +
            "0\n" +
            "Conectado Como DQUIROZ_HEX\t\t\t\n" +
            "Desconectarse\n" +
            "Crear Item  >\n" +
            "\t\n" +
            "Pantalla Grupos de Proveedores\n" +
            "\t\n" +
            "Grupo Ejecución\t\t\n" +
            "DIARIO481\n" +
            "Buscar: Grupo Ejecución\n" +
            "Tipo Servicio\t\t\n" +
            "LOCAL\n" +
            "Buscar: Tipo Servicio\n" +
            "\n" +
            "\n" +
            "\tBuscar\tLimpiar\n" +
            "\n" +
            "Crear Grupo\t | \t\t\n" +
            "Separar Tabla: \n" +
            "\t\n" +
            "Refrescar Tabla: \n" +
            "\t\t\n" +
            "Redefinir Definiciones de Tabla Desactivada: \n" +
            "\t\n" +
            "Definiciones de Tabla: \n" +
            "\t\t\n" +
            "Congelar Columna está desactivado para la tabla . Congelar Columna será activado solo cuando la tabla tenga una barra de desplazamiento horizontal.\n" +
            "Ver Items\tDIARIO481\tLOCAL\t\n" +
            "Seleccionar para eliminar grupo\n" +
            "Crear\n" +
            "DIARIO481\n" +
            "LOCAL\n" +
            " | \t\t\n" +
            "Separar Tabla: \n" +
            "\t\n" +
            "Refrescar Tabla: \n" +
            "\t\t\n" +
            "Redefinir Definiciones de Tabla Desactivada: \n" +
            "\t\n" +
            "Definiciones de Tabla: \n" +
            "\t\t\n" +
            "Congelar Columna está desactivado para la tabla . Congelar Columna será activado solo cuando la tabla tenga una barra de desplazamiento horizontal.\n" +
            "Servicio\t101654994\tJardines de Juan Pablo\t08:00\tSeleccionar para actualizar item\tSeleccionar para eliminar item\n" +
            "\n" +
            "\n" +
            "Copyright (c) 1998, 2017, Oracle y/o sus filiales. Todos los derechos reservados.\n" +
            "Declaración de Privacidad\n";

        if(texto.contains(etiqueta)){
            System.out.println("Si esta el texto");
        } else {
            System.out.println("No esta");
        }
    }
}
