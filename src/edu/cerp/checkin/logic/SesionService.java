package edu.cerp.checkin.logic;

import edu.cerp.checkin.model.Inscripcion;
import edu.cerp.checkin.persistencia.ArchivoManager;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/** * Lógica mínima en memoria (con persistencia simple).
 * Gestiona las inscripciones y usa ArchivoManager para guardar/cargar.
 */
public class SesionService {
    private final List<Inscripcion> inscripciones;
    private final ArchivoManager archivoManager; // Instancia del gestor de persistencia

    /** Constructor: inicializa el servicio cargando datos desde el archivo. */
    public SesionService() {
        this.archivoManager = new ArchivoManager();
        // Carga inicial de datos desde el archivo
        this.inscripciones = new ArrayList<>(archivoManager.cargar());
    }

    /** Registra una nueva inscripción y persiste automáticamente la lista. */
    public void registrar(String nombre, String documento, String curso) {
        if (nombre == null || nombre.isBlank()) nombre = "(sin nombre)";
        if (documento == null) documento = "";
        if (curso == null || curso.isBlank()) curso = "Prog 1";

        // 1. Agregar a la lista en memoria
        inscripciones.add(new Inscripcion(nombre.trim(), documento.trim(), curso.trim(), LocalDateTime.now()));

        // 2. Guardar automáticamente los datos
        archivoManager.guardar(inscripciones);
    }

    /** Retorna una lista inmutable de todas las inscripciones. */
    public List<Inscripcion> listar() {
        return Collections.unmodifiableList(inscripciones);
    }

    /** Busca inscripciones por nombre o documento. */
    public List<Inscripcion> buscar(String q) {
        if (q == null || q.isBlank()) return listar();
        String s = q.toLowerCase();
        return inscripciones.stream()
                .filter(i -> i.getNombre().toLowerCase().contains(s) || i.getDocumento().toLowerCase().contains(s))
                .collect(Collectors.toList());
    }

    /** Genera un resumen de la cantidad total de inscripciones por curso. */
    public String resumen() {
        Map<String, Long> porCurso = inscripciones.stream()
                .collect(Collectors.groupingBy(Inscripcion::getCurso, LinkedHashMap::new, Collectors.counting()));
        StringBuilder sb = new StringBuilder();
        sb.append("Total: ").append(inscripciones.size()).append("\nPor curso:\n");
        for (var e : porCurso.entrySet()) sb.append(" - ").append(e.getKey()).append(": ").append(e.getValue()).append("\n");
        return sb.toString();
    }

    /** * Carga datos de prueba si la lista de inscripciones está vacía
     * (es decir, solo en la primera ejecución si no hay archivo de persistencia).
     */
    public void cargarDatosDemoSiVacio() {
        if (inscripciones.isEmpty()) {
            registrar("Ana Pérez", "51234567", "Prog 2");
            registrar("Luis Gómez", "49887766", "Prog 1");
            registrar("Camila Díaz", "53422110", "Base de Datos");
            System.out.println("Se cargaron datos de demostración (se guardaron automáticamente).");
        } else {
            System.out.println("Datos cargados desde la persistencia. Total: " + inscripciones.size());
        }
    }
}