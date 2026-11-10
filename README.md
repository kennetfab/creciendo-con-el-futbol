# Creciendo con el Futbol

Aplicación móvil Android para la gestión del campeonato amateur "Creciendo con el Fútbol" (Huánuco).

- **Curso:** Desarrollo de Aplicaciones Móviles, Universidad de Huánuco
- **Autor:** Fabián Villegas, Kennet Fredi
- **Docente:** Ing. Omar Sulca

## Descripción

El campeonato se organiza hoy en papel, WhatsApp o Excel, lo que genera errores en la 
tabla de posiciones, cruces de cancha y reclamos. La aplicación permite registrar equipos 
y jugadores, programar partidos, anotar resultados y consultar la tabla de posiciones.

## Tecnologías

- Java
- Android Studio
- Android SDK (minSdk 26, Android 8.0 o superior)
- Material Components
- Arquitectura MVC (paquetes `model`, `view` y `controller`)

## Estructura del proyecto
app/src/main/java/com/udh/creciendofutbol/
├── model/ Clases del dominio y datos de ejemplo
├── view/ Adapters del RecyclerView
└── controller/ Activities: eventos y navegación

## Instalación y ejecución

1. Clonar el repositorio: `git clone https://github.com/kennetfab/creciendo-con-el-futbol.git`
2. Abrir la carpeta en Android Studio y esperar el Gradle Sync.
3. Elegir un emulador o un celular con depuración USB.
4. Pulsar **Run**.

## Módulos terminados (Hito 1)

- Pantalla de inicio con navegación
- Formulario de registro de equipo con validación
- Formulario para programar partido con validación
- Lista de equipos (RecyclerView) y detalle con `putExtra`
- Menú de opciones para moverse entre pantallas

## Capturas

| Inicio | Registro de equipo | Programar partido |
|---|---|---|
| ![Inicio](evidencias/capturas/01_inicio.png) | ![Registro](evidencias/capturas/02_registro_equipo.png) | ![Partido](evidencias/capturas/03_programar_partido.png) |

| Lista de equipos | Detalle | Menú |
|---|---|---|
| ![Lista](evidencias/capturas/04_lista_equipos.png) | ![Detalle](evidencias/capturas/05_detalle_equipo.png) | ![Menú](evidencias/capturas/06_menu_desplegado.png) |