
 Mis Películas y Autores

Una aplicación Android moderna construida con **Jetpack Compose** para gestionar una base de datos de actores y sus películas.

 Características

- **Gestión de Actores**: Añade, edita y visualiza una lista de actores.
- **Catálogo de Películas**: Gestiona las películas asociadas a cada actor.
- **Navegación Fluida**: Implementada con Jetpack Navigation Compose.
- **Persistencia de Datos**: Utiliza Room Database para el almacenamiento local.
- **Arquitectura MVVM**: Separación clara de responsabilidades entre la UI, los ViewModels y los Repositorios.

  Tecnologías Utilizadas

- **Lenguaje**: [Kotlin](https://kotlinlang.org/)
- **UI**: [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material 3)
- **Base de Datos**: [Room](https://developer.android.com/training/data-storage/room)
- **Procesamiento de Anotaciones**: [KSP (Kotlin Symbol Processing)](https://kotlinlang.org/docs/ksp-overview.html)
- **Navegación**: [Navigation Compose](https://developer.android.com/jetpack/compose/navigation)
- **Arquitectura**: Clean Architecture con Repositorios y ViewModels.

 Estructura del Proyecto

- `ui/`: Pantallas (Screens), ViewModels y Temas de Compose.- `data/`: Entidades de Room, DAOs, base de datos y repositorios.
- `MainActivity.kt`: Punto de entrada y configuración de la navegación.

 Configuración del Entorno

- **Android Studio**: Ladybug | 2024.2.1 o superior.
- **JDK**: 11
- **Gradle**: 8.x+
- **Kotlin**: 2.0.21

 Instalación y Ejecución

1. Clona este repositorio.
2. Abre el proyecto en Android Studio.
3. Sincroniza el proyecto con los archivos de Gradle.
4. Ejecuta la aplicación en un emulador o dispositivo físico.
