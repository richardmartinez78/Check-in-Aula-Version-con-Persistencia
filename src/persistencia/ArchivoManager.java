package edu.cerp.checkin.persistencia;

import edu.cerp.checkin.model.Inscripcion;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona el guardado y la carga de datos de inscripciones en un archivo CSV simple.
 * Formato: Nombre|Documento|Curso|FechaHora
 */
public class ArchivoManager {

    private static final String DIRECTORIO_DATOS = "data";
    private static final String NOMBRE_ARCHIVO = "inscripciones.csv";
    private static final String RUTA_COMPLETA = DIRECTORIO_DATOS + File.separator + NOMBRE_ARCHIVO;
    private static final String SEPARADOR = "|";

    /**
     * Guarda la lista completa de inscripciones en el archivo.
     * @param inscripciones La lista de inscripciones a guardar.
     */
    public void guardar(List<Inscripcion> inscripciones) {
        Path directorio = Paths.get(DIRECTORIO_DATOS);
        if (!Files.exists(directorio)) {
            try {
                Files.createDirectories(directorio);
            } catch (IOException e) {
                System.err.println("Error al crear el directorio de datos: " + e.getMessage());
                return;
            }
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(RUTA_COMPLETA))) {
            for (Inscripcion i : inscripciones) {
                writer.println(
                        i.getNombre() + SEPARADOR +
                                i.getDocumento() + SEPARADOR +
                                i.getCurso() + SEPARADOR +
                                i.getFechaHora()
                );
            }
            // System.out.println("DEBUG: Datos guardados en " + RUTA_COMPLETA);
        } catch (IOException e) {
            System.err.println("Error al guardar los datos en el archivo: " + e.getMessage());
        }
    }

    /**
     * Carga las inscripciones desde el archivo.
     * @return Una lista de inscripciones cargadas. Retorna una lista vacía si el archivo no existe o hay errores.
     */
    public List<Inscripcion> cargar() {
        List<Inscripcion> inscripcionesCargadas = new ArrayList<>();
        File archivo = new File(RUTA_COMPLETA);

        if (!archivo.exists()) {
            return inscripcionesCargadas; // Retorna lista vacía si es la primera ejecución.
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] partes = linea.split("\\" + SEPARADOR, -1); // El -1 asegura que las partes vacías se incluyan

                if (partes.length == 4) {
                    try {
                        String nombre = partes[0];
                        String documento = partes[1];
                        String curso = partes[2];
                        LocalDateTime fechaHora = LocalDateTime.parse(partes[3]);

                        inscripcionesCargadas.add(new Inscripcion(nombre, documento, curso, fechaHora));
                    } catch (DateTimeParseException | ArrayIndexOutOfBoundsException e) {
                        System.err.println("Advertencia: Línea corrupta ignorada en el archivo: " + linea);
                    }
                }
            }
            // System.out.println("DEBUG: Cargadas " + inscripcionesCargadas.size() + " inscripciones desde " + RUTA_COMPLETA);
        } catch (IOException e) {
            System.err.println("Error al leer el archivo de datos: " + e.getMessage());
        }

        return inscripcionesCargadas;
    }
}