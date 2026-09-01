Trabajo Práctico N° 1 - Programación Orientada a Objetos en Java

**Cátedra:** Paradigmas de Programación

**Institución:** Universidad Tecnológica Nacional – Facultad Regional Mendoza (UTN-FRM)

**Lenguaje:** Java

**IDE Recomendado:** IntelliJ IDEA

---

## Descripción del Proyecto

Este proyecto consiste en un **Sistema de Gestión de Eventos Universitarios** desarrollado en Java bajo el paradigma Orientado a Objetos. La aplicación permite administrar de manera integrada eventos académicos (charlas, talleres, jornadas, etc.), asignación de salas, creación de actividades y el registro/inscripción de estudiantes en cada una de ellas.

A lo largo del trabajo práctico se abordaron y aplicaron progresivamente los siguientes pilares de la POO:

1. **Encapsulamiento y Ocultamiento de Información:** Control de acceso mediante calificadores (`private`, `public`, `protected`) y métodos de acceso/modificación.


2. **Relaciones entre Objetos:** Implementación práctica de relaciones de **Asociación**, **Agregación** (Evento - Sala), **Composición** (Evento - Actividad) y clases asociativas (Inscripción entre Actividad y Estudiante).


3. **Herencia y Polimorfismo:** Transformación de la clase `Actividad` en una clase abstracta y derivación de las subclases concretas `Charla` y `Taller`, aplicando polimorfismo en el cálculo de costos y renderizado de datos.


4. **Miembros Estáticos y Métodos Finales:** Uso de variables de clase, bloques de inicialización estática y métodos de firmas `final` para impedir la sobrescritura.



---

## Estructura del Dominio (Clases Principales)

* **`EventoUniversitario`:** Representa un evento de la universidad. Contiene un ID constante (`final`), título, costo base, indicador de gratuidad y gestiona la lista de sus actividades (composición) y la sala asignada (agregación).


* **`Sala`:** Representa el espacio físico asignado a un evento. Existe de manera independiente al evento.


* **`Estudiante`:** Modela a los alumnos de la institución mediante legajo y nombre.


* **`Actividad` (Clase Abstracta):** Define la estructura base de las actividades de un evento. Posee un `CUPO_MINIMO` estático, una lista de inscripciones y declara los métodos abstractos `calcularCostoMateriales()` y `getTipo()`.


* **`Charla` (Subclase):** Actividad orientada a un disertante. No genera costo adicional de materiales ($0).


* **`Taller` (Subclase):** Actividad práctica que calcula su costo de materiales según requiera o no el uso de computadoras notebooks ($5000 / $2000).




* **`Inscripcion`:** Clase asociativa que vincula un `Estudiante` a una `Actividad` registrando la fecha de inscripción (`LocalDate`) y su estado.


* **`App`:** Clase principal con el método `main` desde donde se ejecuta la lógica dinámica de carga, interacción por consola y salida de resultados.



---


## Cómo Ejecutar el Proyecto

1. **Clonar el repositorio:**
```bash
git clone https://github.com/TU_USUARIO/PP_TP1_LEGAJO.git

```


2. **Abrir en IntelliJ IDEA:**
* Selecciona `File -> Open...` y elige la carpeta raíz del proyecto clonado.

* Asegúrate de tener configurado un **JDK 11** o superior.


3. **Ejecutar:**
* Localiza la clase `App.java` dentro del paquete `src`.
* Haz clic derecho sobre `App.java` y selecciona `Run 'App.main()'`.

4. **Importante:**
Durante la ejecución en la terminal, el sistema solicitará el tipo de actividad. Debe ingresar charla o taller escribiendo la opción en minúsculas para asegurar su correcto procesamiento.
