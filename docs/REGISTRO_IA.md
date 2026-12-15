# Registro de uso de IA

Durante la Actividad 1 usé Codex en el chat para resolver dudas y preparar cambios puntuales en FitTwin. Este registro describe lo que se pidió, qué se incorporó y qué se comprobó.

| Tarea y petición | Qué generó Codex | Qué se aceptó o corrigió y por qué |
| --- | --- | --- |
| Interpretar el enunciado y adaptar la idea a Kotlin y Android Studio. | Propuesta de fases, tres pantallas y una primera versión con prendas de ejemplo. | Se eligió Kotlin con Compose. Se limitó esta entrega a navegación y datos locales. El APK descargable y la API de catálogo quedaron como propuestas para actividades posteriores. |
| Preparar Git y el README inicial. | Comandos para el primer commit y GitHub, reglas para excluir archivos locales y un borrador de README. | Se guardó la plantilla inicial y después se añadió el README. Se corrigió la ruta de trabajo al mover el proyecto a una carpeta sin tildes para evitar el bloqueo de compilación en Windows. |
| Configurar Gradle, el entorno y ktlint. | Indicaciones para crear `.env.example`, bloquear dependencias y añadir ktlint al catálogo. | Se generaron los lockfiles con Gradle. Se declaró que la versión actual usa datos locales y no requiere credenciales. |
| Diagnosticar los fallos de ktlint. | Interpretación del fallo de `GradleWorkerMain` y revisión de los informes de ktlint. | Se probó `GRADLE_USER_HOME` con una ruta sin tildes. Se sustituyeron las importaciones con comodín de las pruebas por `assertEquals` y se ajustó `.editorconfig` para conservar los nombres convencionales de las funciones de Compose. |
| Completar la navegación y los elementos compartidos. | Cambios para conectar Inicio, Mi armario y Probador, aplicar una barra común y centralizar el espaciado. | Se conservaron las prendas y pantallas ya preparadas. Se actualizó el lockfile y se verificó el formato, Android Lint y la compilación. Se instaló el APK y se probaron los recorridos y botones Atrás en el emulador. |
| Documentar la estructura y el trabajo asistido. | Borradores de arquitectura y de este registro a partir del contenido del proyecto y las comprobaciones realizadas. | Se revisaron las carpetas del proyecto y se actualizó el README para que describa las pantallas que ya existen. |

## Integración en el IDE

Android Studio mostró `codex-local` como instalado mediante la configuración ACP. Las interacciones descritas arriba corresponden a este chat. Si se realiza una prueba adicional dentro del IDE, se anotarán aquí la petición, el resultado y la revisión.