package edu.cerp.checkin.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Inscripcion {
    private final String nombre;
    private final String documento;
    private final String curso;
    private final LocalDateTime fechaHora;

    // Formato usado para la persistencia
    public static final DateTimeFormatter PERSISTENCE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    public Inscripcion(String nombre, String documento, String curso, LocalDateTime fechaHora) {
        this.nombre = nombre;
        this.documento = documento;
        this.curso = curso;
        this.fechaHora = fechaHora;
    }

    public String getNombre() { return nombre; }
    public String getDocumento() { return documento; }
    public String getCurso() { return curso; }
    public LocalDateTime getFechaHora() { return fechaHora; }

    /**
     * Convierte la inscripción a una línea de texto para guardarla.
     * Formato: Nombre|Documento|Curso|FechaHora
     */
    @Override
    public String toString() {
        return String.join("|",
                nombre,
                documento,
                curso,
                fechaHora.format(PERSISTENCE_FORMATTER)
        );
    }
}