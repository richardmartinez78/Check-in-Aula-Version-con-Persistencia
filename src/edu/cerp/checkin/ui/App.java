package edu.cerp.checkin;

import edu.cerp.checkin.console.MainConsole;
import edu.cerp.checkin.logic.SesionService;
import edu.cerp.checkin.ui.CheckInGUI;

public class App {
    public static void main(String[] args) {
        // Por defecto, NO usa GUI
        boolean usarGui = false;

        // Verifica si se proporcionó el argumento "--gui"
        for (String a : args) {
            if ("--gui".equalsIgnoreCase(a)) {
                usarGui = true;
                break;
            }
        }

        SesionService service = new SesionService();

        // Carga datos persistidos o crea datos de prueba si el archivo está vacío
        service.cargarDatosDemoSiVacio();

        // Decide qué modo ejecutar
        if (usarGui) {
            System.out.println("Iniciando en modo GUI...");
            CheckInGUI.show(service);
        } else {
            // Se ejecuta si no se pasa el argumento --gui
            MainConsole.run(service);
        }
    }
}