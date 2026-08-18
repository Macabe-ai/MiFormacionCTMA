# Mi Formación CTMA - Aplicación Móvil

## 1. Definición del Problema
Los aprendices del CTMA suelen administrar actividades, enlaces, evidencias y fechas límite en diferentes canales desorganizados. Esto produce olvidos, entregas extemporáneas y poca trazabilidad de su proceso formativo. "Mi Formación CTMA" centraliza la gestión de compromisos en una interfaz móvil nativa y accesible.

## 2. Tipos de Usuario y Necesidades
* **Aprendiz:** Necesita consultar sus compromisos pendientes y registrar avances para mantener su proceso al día.
* **Instructor:** Necesita comunicar actividades y criterios de evaluación claros para mantener trazabilidad formativa.

## 3. Historias de Usuario e Historias de Aceptación
* **HU-01:** Como aprendiz, quiero ver mi próximo compromiso formativo en la pantalla de inicio para organizar mi tiempo de estudio.
    * **Criterio de Aceptación:** Al abrir la app, la pantalla principal debe desplegar una tarjeta visible con el nombre de la actividad, la fecha límite y el estado actual.
* **HU-02:** Como aprendiz, quiero consultar el estado de mis evidencias para saber qué entregas me faltan.
    * **Criterio de Aceptación:** La interfaz debe clasificar visualmente los compromisos entre "En progreso", "Completada" y "Pendiente".
* **HU-03:** Como instructor, quiero visualizar el resumen del grupo para hacer seguimiento a las entregas.
    * **Criterio de Aceptación:** El sistema debe permitir filtrar la lista de actividades por ficha y estado de entrega.

## 4. Ejecución del Proyecto
* **Lenguaje:** Kotlin
* **Framework:** Jetpack Compose
* **Mínimo SDK:** API 24 (Android 7.0)