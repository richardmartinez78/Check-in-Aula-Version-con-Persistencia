🏫 Check-in Aula – Versión con Persistencia
Este proyecto corresponde a la actividad “Check-in Aula – Versión con Persistencia”, desarrollada en Java.
El objetivo fue actualizar una versión previa del sistema para incorporar persistencia de datos, manteniendo el funcionamiento tanto en modo consola como en modo gráfico (GUI).


---

💡 Descripción del proyecto
Check-in Aula es una aplicación que permite registrar, visualizar y guardar automáticamente las inscripciones de estudiantes en un aula.
 El sistema almacena los datos en un archivo CSV, de forma que al reiniciar la aplicación los registros permanecen guardados.
La interfaz gráfica fue rediseñada para ofrecer un aspecto más estético, claro y funcional, utilizando componentes Swing, una tabla de inscripciones y botones de acción.


---

## ✅ Qué debe hacer (mínimo)

* Registrar inscripciones (Nombre, Documento, Curso, Hora automática).
* Listar todas y buscar por texto.
* Mostrar un resumen básico por curso.
* **Sin validaciones complejas** (flujo básico, se permiten duplicados).

---

⚙️ Funcionalidades principales
·	Registrar una nueva inscripción con:
o	Nombre del estudiante
o	Documento
o	Curso
o	Fecha y hora del registro
·	Mostrar todas las inscripciones en una tabla GUI o en consola.
·	Guardado automático de datos en data/inscripciones.csv.
·	Carga automática del archivo CSV al iniciar el sistema.
·	Botones para registrar nuevas inscripciones y actualizar la tabla en tiempo real.
·	Interfaz con diseño limpio y responsivo en Swing.
·	No se implementó algoritmo para validación de documento.


```
🧩 Estructura del proyecto
Check_in_aula/
├─ src/
│  ├─ edu.cerp.checkin.model/
│  │   └─ Inscripcion.java
│  ├─ edu.cerp.checkin.logic/
│  │   └─ SesionService.java
│  ├─ edu.cerp.checkin.persistencia/
│  │   └─ ArchivoManager.java
│  ├─ edu.cerp.checkin.ui/
│  │   ├─ App.java
│  │   └─ CheckInGUI.java
│  └─ edu.cerp.checkin.console/
│      └─ MainConsole.java
├─ data/
│  └─ inscripciones.csv
├─ persistencia/
│  └─ SArchuviManager.java
└─ README.md

```

---

🖥️ Ejecución

🔹 Modo Consola
Permite realizar el registro y visualización desde la terminal.
java -cp out edu.cerp.checkin.ui.App

🔹 Modo Gráfico (GUI)
Lanza la interfaz visual con tabla y botones interactivos.
java -cp out edu.cerp.checkin.ui.App --gui

```

💾 Persistencia

Para evitar que los registros se pierdan al cerrar la aplicación, implementé un sistema de guardado y carga automática usando archivos.
 Esto lo manejo con la clase ArchivoManager, que se encarga de leer y escribir los datos sin que el usuario tenga que preocuparse por nada.
Cada vez que se registra un nuevo alumno (o al iniciar la aplicación), el SesionService llama a ArchivoManager.

 Los datos se guardan en la carpeta data/, dentro del archivo inscripciones.csv.
 Si el archivo existe, se cargan las inscripciones; si no, el sistema crea uno nuevo con datos iniciales.
Elegí el formato CSV (valores separados por |) porque es simple, práctico y cumple perfectamente con los objetivos del proyecto:
·	Fácil de revisar: al ser texto plano, se puede abrir en Notepad, Calc o Excel y ver todo lo que se guarda.
·	Sin librerías externas: se maneja solo con las clases estándar de Java (java.io y java.nio).
·	Cumple el requisito de persistencia: ofrece una solución clara, ligera y funcional para mantener los datos entre ejecuciones.



```

🛠️ Requisitos técnicos
·	Java 17 o superior
·	IDE: IntelliJ IDEA (en este caso)
·	No requiere conexión a Internet
·	Compatible con Windows, Linux y macOS

---

🧠 Reflexión final

Este proyecto permitió afianzar el uso de estructuras de datos, programación orientada a objetos y métodos de persistencia en Java.
Además, supuso la oportunidad de aplicar conceptos de diseño de interfaz (Swing) y separación lógica entre capas (model, logic, persistencia, ui, console).
El resultado es un sistema completo, funcional y extensible, que combina lo aprendido sobre desarrollo de aplicaciones con interfaz gráfica y almacenamiento permanente de datos.


---

📸 Evidencia de funcionamiento

Video en Youtube, ejecución del sistema: https://youtu.be/wzfY46LIJ4Y

