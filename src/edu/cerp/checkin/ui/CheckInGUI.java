package edu.cerp.checkin.ui;

import edu.cerp.checkin.logic.SesionService;
import edu.cerp.checkin.model.Inscripcion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class CheckInGUI extends JFrame {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
    private final SesionService service;
    private final DefaultTableModel tableModel;
    private final JTable tablaInscripciones;

    /**
     * Constructor de la GUI
     * @param service El servicio de lógica de negocio.
     */
    public CheckInGUI(SesionService service) {
        super("Check-in Aula - Versión con Persistencia");
        this.service = service;
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout(10, 10));

        // --- Configuración de la Tabla ---
        String[] columnNames = {"Nombre", "Documento", "Curso", "Hora de Registro"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            // Deshabilita la edición de celdas
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaInscripciones = new JTable(tableModel);
        tablaInscripciones.setFont(new Font("SansSerif", Font.PLAIN, 14));
        tablaInscripciones.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(tablaInscripciones);
        this.add(scrollPane, BorderLayout.CENTER);

        // --- Panel de Botones y Resumen ---
        JPanel bottomPanel = new JPanel(new GridLayout(1, 2, 10, 0));

        // 1. Botón de Registro
        JButton btnRegistrar = new JButton("Registrar Nueva Inscripción");
        btnRegistrar.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnRegistrar.addActionListener(e -> mostrarDialogoRegistro());
        bottomPanel.add(btnRegistrar);

        // 2. Resumen
        JButton btnResumen = new JButton("Mostrar Resumen por Curso");
        btnResumen.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnResumen.addActionListener(e -> mostrarResumen());
        bottomPanel.add(btnResumen);

        this.add(bottomPanel, BorderLayout.SOUTH);

        // Carga los datos iniciales y ajusta la ventana
        cargarDatosTabla();
        this.pack();
        this.setSize(800, 600); // Tamaño fijo para mejor visualización
        this.setLocationRelativeTo(null); // Centrar en pantalla
    }

    /**
     * Muestra el diálogo para registrar un nuevo alumno.
     */
    private void mostrarDialogoRegistro() {
        JTextField nombreField = new JTextField(15);
        JTextField documentoField = new JTextField(10);
        String[] cursos = {"Prog 1", "Prog 2", "Base de Datos", "Redes"};
        JComboBox<String> cursoComboBox = new JComboBox<>(cursos);

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.add(new JLabel("Nombre Completo:"));
        panel.add(nombreField);
        panel.add(new JLabel("Documento (C.I.):"));
        panel.add(documentoField);
        panel.add(new JLabel("Curso:"));
        panel.add(cursoComboBox);

        int result = JOptionPane.showConfirmDialog(this, panel,
                "Registrar Inscripción", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            try {
                service.registrar(
                        nombreField.getText(),
                        documentoField.getText(),
                        (String) cursoComboBox.getSelectedItem()
                );
                cargarDatosTabla();
                JOptionPane.showMessageDialog(this, "Inscripción registrada con éxito.",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al registrar: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Muestra el resumen de inscripciones por curso.
     */
    private void mostrarResumen() {
        String resumen = service.resumen();
        JOptionPane.showMessageDialog(this, resumen,
                "Resumen de Inscripciones", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Carga todos los datos del servicio a la tabla.
     */
    private void cargarDatosTabla() {
        tableModel.setRowCount(0); // Limpia la tabla
        List<Inscripcion> lista = service.listar();

        for (Inscripcion i : lista) {
            // Usamos getFechaHora(), que es el método correcto
            String fechaFormateada = i.getFechaHora().format(DATE_FORMATTER);
            tableModel.addRow(new Object[]{
                    i.getNombre(),
                    i.getDocumento(),
                    i.getCurso(),
                    fechaFormateada
            });
        }
    }

    /**
     * Método estático para lanzar la GUI desde la clase App.
     * @param service El servicio de lógica.
     */
    public static void show(SesionService service) {
        SwingUtilities.invokeLater(() -> {
            new CheckInGUI(service).setVisible(true);
        });
    }
}