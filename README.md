<p align="center">
  <img src="logo.png" alt="UbiGO Logo" width="350">
</p
# UbiGO - Sistema de ubicación para personas con discapacidad

UbiGO es una aplicación de escritorio desarrollada en Java que permite calcular y visualizar rutas óptimas dentro de un campus universitario. El sistema destaca por su enfoque inclusivo, utilizando la Teoría de Grafos y el algoritmo de Dijkstra para trazar caminos que respetan las restricciones físicas (escaleras, rampas, estado del suelo) según el perfil de movilidad o discapacidad del usuario.

## 🚀 Características Principales

* **Cálculo de Rutas Accesibles:** Evaluación dinámica de pesos en el grafo cruzando la topología física con el perfil del usuario (ej. silla de ruedas, muletas).
* **Arquitectura MVC:** Separación estricta entre la lógica de negocio (Modelo), la interfaz gráfica (Vista) y la orquestación de eventos (Controlador).
* **Interfaz Gráfica Interactiva:** Renderizado dinámico del mapa del campus utilizando `Java Swing` y `Graphics2D`.
* **Validaciones en Tiempo Real:** Manejo de excepciones y alertas lógicas preventivas.

## 🛠️ Tecnologías Utilizadas

* **Lenguaje:** Java
* **Interfaz Gráfica:** Java Swing (`JFrame`, `JPanel`, `Graphics2D`)
* **Paradigmas:** Programación Orientada a Objetos (POO), Modelo-Vista-Controlador (MVC)

## 📋 Prerrequisitos

Para ejecutar este proyecto, necesitas tener instalado en tu sistema:
* [Java Development Kit (JDK)](https://www.oracle.com/java/technologies/downloads/) versión 8 o superior.
* Un entorno de desarrollo integrado (IDE) compatible con Java (como Apache NetBeans, IntelliJ IDEA o Eclipse).

## ⚙️ Instrucciones de Instalación y Ejecución

### Opción 1: Usando Apache NetBeans (Recomendado)

1. Descarga este repositorio en tu computadora haciendo clic en el botón verde **"Code"** y luego en **"Download ZIP"**.
2. Descomprime el archivo `.zip` en tu carpeta de proyectos.
3. Abre Apache NetBeans.
4. Ve al menú superior y selecciona **File > Open Project...** (Archivo > Abrir Proyecto).
5. Navega hasta la carpeta que descomprimiste, selecciónala y haz clic en **Open Project**.
6. En la pestaña de proyectos, despliega las carpetas hasta encontrar el paquete `controlador` y la clase `ControladorUbiGO.java`.
7. Haz clic derecho sobre `ControladorUbiGO.java` y selecciona **Run File** (Ejecutar Archivo) para iniciar la aplicación.

### Opción 2: Usando la Terminal (Consola)

1. Clona el repositorio en tu máquina local:
   ```bash
   git clone [https://github.com/TU_USUARIO/TU_REPOSITORIO.git](https://github.com/TU_USUARIO/TU_REPOSITORIO.git)

2.Navega al directorio de los archivos fuente:

Bash
cd UbiGO/src

3.Compila los archivos:

Bash
javac controlador/ControladorUbiGO.java

4.Ejecuta el programa:

Bash
java controlador.ControladorUbiGO

*(Nota: Recuerda cambiar `TU_USUARIO/TU_REPOSITORIO.git` por el enlace real de tu repositorio de GitHub antes de guardar).*
