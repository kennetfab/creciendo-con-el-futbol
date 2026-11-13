# Bitácora de desarrollo - Hito 1

## 05/11/2026
- **Avance:** creé el proyecto en Android Studio (Java, minSdk 26), el repositorio privado en GitHub, invité al docente como colaborador y subí el commit inicial.
- **Dificultad:** el `git push` fallaba con "Repository not found" aunque el repositorio existía.
- **Solución:** la PC del laboratorio tenía guardadas credenciales de otra cuenta de GitHub. Las borré con `cmdkey` y el Administrador de credenciales de Windows, y volví a iniciar sesión con mi cuenta desde el navegador.

## 05/11/2026
- **Avance:** creé los paquetes `model`, `view` y `controller`, y moví `MainActivity` a `controller`.
- **Dificultad:** Gradle marcó errores de AAR metadata: las librerías androidx pedían compilar con una versión de Android más nueva que la del proyecto.
- **Solución:** ajusté las versiones de las librerías y subí `compileSdk` a 35 en `app/build.gradle.kts`. Después de sincronizar, el proyecto compiló.

## 10/11/2026
- **Avance:** probé la aplicación en el emulador (navegación, menú, formularios con validación, RecyclerView y detalle con `putExtra`), tomé las 6 capturas y las subí a `evidencias/capturas`.
- **Dificultad:** el `git push` volvió a fallar con "Repository not found".
- **Solución:** la PC había vuelto a guardar credenciales de otra cuenta. Borré la entrada `git:https://github.com` y volví a iniciar sesión con mi cuenta.