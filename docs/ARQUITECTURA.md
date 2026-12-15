# Arquitectura de FitTwin

FitTwin es una aplicación Android nativa en Kotlin con Jetpack Compose y Material 3. La primera entrega permite recorrer Inicio, Mi armario y Probador con prendas de ejemplo. El proyecto tiene un módulo Android llamado `app`.

## Árbol del proyecto

```text
FitTwin/
├── .editorconfig
├── .env.example
├── .gitignore
├── README.md
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── settings-gradle.lockfile
├── settings.gradle.kts
├── docs/
│   ├── ARQUITECTURA.md
│   └── REGISTRO_IA.md
├── gradle/
│   ├── gradle-daemon-jvm.properties
│   ├── libs.versions.toml
│   └── wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties
└── app/
    ├── .gitignore
    ├── build.gradle.kts
    ├── gradle.lockfile
    └── src/
        ├── main/
        │   ├── AndroidManifest.xml
        │   ├── java/com/example/fittwin/
        │   │   ├── MainActivity.kt
        │   │   └── ui/
        │   │       ├── FitTwinApp.kt
        │   │       ├── components/
        │   │       │   ├── FitTwinTopBar.kt
        │   │       │   └── GarmentCard.kt
        │   │       ├── fittingroom/FittingRoomScreen.kt
        │   │       ├── home/HomeScreen.kt
        │   │       ├── wardrobe/
        │   │       │   ├── SampleGarments.kt
        │   │       │   └── WardrobeScreen.kt
        │   │       └── theme/
        │   │           ├── Color.kt
        │   │           ├── Spacing.kt
        │   │           ├── Theme.kt
        │   │           └── Type.kt
        │   ├── keepRules/rules.keep
        │   └── res/
        │       ├── drawable/
        │       ├── mipmap-*/
        │       ├── values/
        │       └── xml/
        ├── test/java/com/example/fittwin/ExampleUnitTest.kt
        └── androidTest/java/com/example/fittwin/ExampleInstrumentedTest.kt
```

## Archivos de configuración

| Archivo | Función |
| --- | --- |
| `.editorconfig` | Configura la excepción de la regla de nombres de ktlint para funciones con `@Composable`. |
| `.env.example` | Documenta que esta versión usa datos locales y no requiere claves ni variables de entorno. |
| `.gitignore` | Excluye compilaciones, cachés, configuración del IDE, `local.properties`, `.env` y `.env.local`. |
| `README.md` | Presenta FitTwin, sus tecnologías y los pasos para ejecutarlo en otro equipo. |
| `build.gradle.kts` | Declara los plugins de la raíz que se aplican en el módulo Android. |
| `gradle.properties` | Define ajustes generales de Gradle, como memoria, caché de configuración y estilo de Kotlin. |
| `gradlew` y `gradlew.bat` | Ejecutan el Gradle Wrapper en sistemas Unix y Windows, respectivamente. |
| `settings.gradle.kts` | Da nombre al proyecto, incluye `:app`, configura repositorios y registra el resolvedor de herramientas Java. |
| `settings-gradle.lockfile` | Guarda el estado de bloqueo de dependencias resueltas durante la configuración de Gradle. |
| `gradle/libs.versions.toml` | Centraliza versiones y alias de bibliotecas y plugins, incluidos Navigation Compose y ktlint. |
| `gradle/gradle-daemon-jvm.properties` | Define los criterios de JVM para el daemon de Gradle. |
| `gradle/wrapper/` | Contiene el JAR del Wrapper y las propiedades con la distribución de Gradle. |
| `app/.gitignore` | Excluye la carpeta de compilación del módulo. |
| `app/build.gradle.kts` | Activa Compose y ktlint, configura Android y declara las dependencias del módulo. FitTwin compila con API 37 y admite dispositivos desde API 24. |
| `app/gradle.lockfile` | Registra las versiones resueltas del módulo, incluidas las dependencias indirectas. Gradle lo actualiza al ejecutar `:app:dependencies --write-locks`. |

`local.properties` es un archivo de cada equipo que señala la ubicación del SDK. Gradle genera `.gradle/`, `.kotlin/` y las carpetas `build/`. Android Studio genera `.idea/`. Las carpetas locales `output/` y `tmp/` quedan fuera del árbol de entrega y deben mantenerse fuera de los commits.

## Organización de las fuentes

- **`main/java/com/example/fittwin/`** contiene el código Kotlin principal. `MainActivity.kt` es la actividad de entrada y aplica `FitTwinTheme` antes de mostrar `FitTwinApp`.
- **`ui/`** contiene `FitTwinApp.kt`, que aloja el `NavHost`, decide los destinos y pasa las acciones a los botones de las pantallas.
- **`ui/home/`** contiene Inicio y los accesos a Mi armario y Probador.
- **`ui/wardrobe/`** contiene la pantalla del armario y los datos de muestra. `SampleGarments.kt` define `Garment` y las dos prendas que también muestra el probador.
- **`ui/fittingroom/`** muestra las prendas del conjunto y ofrece una acción para ir al armario.
- **`ui/components/`** reúne `FitTwinTopBar`, que se muestra en las tres pantallas, y `GarmentCard`, que se reutiliza en el armario y el probador.
- **`ui/theme/`** centraliza colores, tipografía y espaciado. `Theme.kt` aplica el tema de Material 3.
- **`main/res/`** contiene recursos de Android. `drawable/` y `mipmap-*/` guardan los recursos del icono. `values/` guarda textos, colores y el tema XML. `xml/` contiene las reglas de copia y transferencia de datos.
- **`main/keepRules/`** contiene las reglas de conservación para la optimización de la variante de publicación.
- **`test/`** contiene la prueba unitaria de ejemplo que se ejecuta en la JVM. **`androidTest/`** contiene la prueba instrumentada de ejemplo que requiere un dispositivo o emulador.
- **`AndroidManifest.xml`** declara la aplicación y la actividad que abre Android al tocar su icono.

La organización es **por funcionalidad** porque Inicio, Mi armario y Probador pueden crecer en paquetes propios. Las pantallas reciben acciones mediante parámetros y se dedican a dibujar su contenido. El controlador de navegación vive en `FitTwinApp`. Las prendas de ejemplo se comparten desde el armario para mantener un único conjunto de datos durante esta entrega.

## Revisión del código y del entorno

| Punto revisado | Conclusión |
| --- | --- |
| Sobreingeniería | Un módulo y tres pantallas son suficientes para el alcance. Las prendas se cargan desde una lista local. |
| Secretos y entorno | La app funciona sin claves. `.env.local` y `local.properties` están cubiertos por `.gitignore`. Antes de subir los cambios se revisa la lista de archivos preparados. |
| Fronteras de código | Las pantallas reciben acciones, la navegación se concentra en `FitTwinApp` y los componentes y estilos comunes se reutilizan. |
| Capacidad de explicar el proyecto | Se ha identificado el punto de entrada, el recorrido de navegación y la función de los scripts, el catálogo y los lockfiles. |
| Verificación | Tras implementar las pantallas pasaron `ktlintCheck`, `lintDebug` y `assembleDebug`. Se probó en el emulador abrir el armario y el probador, volver al armario y regresar a Inicio. |

La revisión recoge los puntos que aparecen en el enunciado de la Actividad 1. Queda cotejarla con la hoja de teoría del módulo cuando esté disponible.