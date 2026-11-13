# Creciendo con el Fútbol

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
- Room (base de datos local SQLite)
- Arquitectura MVC (paquetes `model`, `view` y `controller`)

## Estructura del proyecto

```
app/src/main/java/com/udh/creciendofutbol/
├── model/       Entidades (Campeonato, Equipo), DAO y base de datos Room
├── view/        Adapters del RecyclerView
└── controller/  Activities: eventos, validaciones y navegación
```

## Instalación y ejecución

1. Clonar el repositorio: `git clone https://github.com/kennetfab/creciendo-con-el-futbol.git`
2. Abrir la carpeta en Android Studio y esperar el Gradle Sync.
3. Elegir un emulador o un celular con depuración USB.
4. Pulsar **Run**.

## Módulos terminados (Hito 2: avance 30 %)

| N.º | Módulo | Peso |
|---|---|---|
| 1 | Inicio y menú de navegación | 5 % |
| 2 | Campeonatos (registrar, listar y eliminar con Room) | 10 % |
| 3 | Registro de equipos (validación y Room) | 10 % |
| 4 | Lista (RecyclerView) y detalle de equipos | 5 % |

El detalle del cálculo está en `PLAN_DE_AVANCE.docx` y el trabajo diario en `BITACORA.docx`.

## Capturas

| Inicio | Registro de equipo | Lista de equipos |
|---|---|---|
| ![Inicio](evidencias/capturas/01_inicio.png) | ![Registro](evidencias/capturas/02_registro_equipo.png) | ![Lista](evidencias/capturas/04_lista_equipos.png) |

| Detalle | Menú | Campeonato | Equipos |
|---|---|---|---|
| ![Detalle](evidencias/capturas/05_detalle_equipo.png) | ![Menú](evidencias/capturas/06_menu_desplegado.png) | ![Campeonato](evidencias/capturas/07_campeonato.png) | ![Equipos](evidencias/capturas/08_equipos.png) |