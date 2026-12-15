# FitTwin

FitTwin es un proyecto de aplicación Android para organizar la ropa en un armario digital y previsualizar conjuntos en un probador virtual. Va dirigido a personas que quieren tener a mano las prendas que ya tienen y decidir qué ponerse combinándolas.

El contenido multimedia previsto incluye fotografías de las prendas y un vídeo breve que explique cómo fotografiarlas por delante y por detrás.

## Estado del proyecto

FitTwin se desarrolla como parte del módulo de Programación Multimedia y Dispositivos Móviles (PMDM) de 2.º de DAM. La primera entrega incluye tres pantallas navegables: Inicio, Mi armario y Probador. El armario y el probador muestran dos prendas de ejemplo.

## Tecnologías

- **Kotlin** para desarrollar la aplicación nativa de Android.
- **Jetpack Compose y Material 3** para construir la interfaz y reutilizar componentes y estilos entre pantallas.
- **Gradle Wrapper** para descargar la versión de Gradle del proyecto y compilar la aplicación.
- **Android Studio** para compilar y ejecutar la app. **VS Code** como editor complementario y **Codex** como asistente durante el desarrollo.
- **Git y GitHub** para el control de versiones y la entrega del proyecto.

## Cómo instalar y ejecutar FitTwin

1. Instala Git y Android Studio. Desde el SDK Manager de Android Studio, instala la plataforma **Android SDK API 37**, que requiere la configuración de compilación del proyecto.
2. Clona el repositorio. Como es privado, necesitas iniciar sesión en GitHub con una cuenta que tenga acceso.

   ```bash
   git clone https://github.com/martinalvirapascual/FitTwin.git
   ```

3. Abre en Android Studio la carpeta `FitTwin` que se acaba de crear, la que contiene `settings.gradle.kts` y `gradlew.bat`. En Windows, usa una ruta sin tildes, como `C:\Proyectos\FitTwin`, para evitar el bloqueo de Gradle por la ruta.
4. Espera a que termine la sincronización de Gradle. La primera sincronización necesita conexión a internet para descargar las dependencias.
5. Selecciona un emulador o conecta un móvil con **Android 7.0 (API 24) o superior** y depuración USB activada. Elige la configuración `app` y pulsa **Run ▶**. Debe aparecer Inicio, desde donde puedes abrir Mi armario y Probador.

## Documentación

- [Arquitectura del proyecto](docs/ARQUITECTURA.md)
- [Registro de uso de IA](docs/REGISTRO_IA.md)

## Próximas fases

- **API prevista.** Consultar un catálogo de prendas con nombre, categoría, tallas e imagen. La integración está prevista para la Actividad 3.
- **Publicación prevista.** Generar un APK firmado con Android Studio y Gradle y distribuirlo mediante GitHub Releases en la Actividad 4.