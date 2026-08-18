package com.example.miformacionctma.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.miformacionctma.data.ActividadFormativa
import com.example.miformacionctma.ui.components.TarjetaActividad
import com.example.miformacionctma.ui.theme.MiFormacionCTMATheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaActividades(
    actividades: List<ActividadFormativa> = remember {
        listOf(
            ActividadFormativa(
                id = "ACT-01",
                titulo = "Introducción al desarrollo de aplicaciones móviles",
                descripcion = "Reconocer los conceptos principales del desarrollo móvil.",
                progreso = 100,
                diasRestantes = 0,
                prioridad = "Alta"
            ),
            ActividadFormativa(
                id = "ACT-02",
                titulo = "Configuración del entorno Android Studio",
                descripcion = "Preparar el entorno de desarrollo para trabajar con Kotlin y Compose.",
                progreso = 90,
                diasRestantes = 1,
                prioridad = "Alta"
            ),
            ActividadFormativa(
                id = "ACT-03",
                titulo = "Fundamentos del lenguaje Kotlin",
                descripcion = "Aplicar variables, funciones, clases y estructuras de control.",
                progreso = 75,
                diasRestantes = 2,
                prioridad = "Media"
            ),
            ActividadFormativa(
                id = "ACT-04",
                titulo = "Construcción de interfaces con Jetpack Compose",
                descripcion = "Crear interfaces declarativas utilizando componentes Compose.",
                progreso = 60,
                diasRestantes = 3,
                prioridad = "Alta"
            ),
            ActividadFormativa(
                id = "ACT-05",
                titulo = "Uso de componentes Material 3",
                descripcion = "Aplicar componentes y estilos de Material 3 en la aplicación.",
                progreso = 50,
                diasRestantes = 4,
                prioridad = "Media"
            ),
            ActividadFormativa(
                id = "ACT-06",
                titulo = "Manejo de listas y desplazamiento en Compose",
                descripcion = "Implementar listas eficientes utilizando LazyColumn.",
                progreso = 40,
                diasRestantes = 5,
                prioridad = "Media"
            ),
            ActividadFormativa(
                id = "ACT-07",
                titulo = "Implementación de estados en interfaces",
                descripcion = "Representar diferentes estados de una pantalla de actividades.",
                progreso = 30,
                diasRestantes = 6,
                prioridad = "Media"
            ),
            ActividadFormativa(
                id = "ACT-08",
                titulo = "Pruebas de accesibilidad de la aplicación",
                descripcion = "Revisar que la información pueda ser comprendida mediante tecnologías de asistencia.",
                progreso = 20,
                diasRestantes = 7,
                prioridad = "Alta"
            ),
            ActividadFormativa(
                id = "ACT-09",
                titulo = "Preparar documentación final del proyecto de desarrollo de aplicaciones móviles Android",
                descripcion = "Organizar la documentación necesaria para presentar el proyecto.",
                progreso = 10,
                diasRestantes = 8,
                prioridad = "Alta"
            ),
            ActividadFormativa(
                id = "ACT-10",
                titulo = "Revisión y entrega del proyecto",
                descripcion = "Verificar el funcionamiento general y preparar la entrega final.",
                progreso = 0,
                diasRestantes = 10,
                prioridad = "Alta"
            )
        )
    },
    onActividadClick: (ActividadFormativa) -> Unit = {},
    onAgregarActividad: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Mi Formación CTMA",
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }
    ) { paddingValues ->

        if (actividades.isEmpty()) {

            EstadoVacio(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                onAgregarActividad = onAgregarActividad
            )

        } else {

            val actividadesCompletadas =
                actividades.count { it.progreso >= 100 }

            val actividadesEnProceso =
                actividades.count {
                    it.progreso in 1..99
                }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(
                    horizontal = 16.dp,
                    vertical = 16.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                item {
                    Text(
                        text = "Actividades formativas",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.semantics {
                            heading()
                        }
                    )
                }

                item {
                    Text(
                        text = "${actividades.size} actividades · " +
                                "$actividadesCompletadas completadas · " +
                                "$actividadesEnProceso en proceso",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                items(
                    items = actividades,
                    key = { it.id }
                ) { actividad ->

                    TarjetaActividad(
                        actividad = actividad,
                        onClick = {
                            onActividadClick(actividad)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun EstadoVacio(
    modifier: Modifier = Modifier,
    onAgregarActividad: () -> Unit
) {
    Box(
        modifier = modifier.padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "No tienes actividades registradas.",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Puedes agregar una actividad para comenzar.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Button(
                onClick = onAgregarActividad
            ) {
                Text(
                    text = "Agregar actividad"
                )
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true,
    name = "Pantalla normal"
)
@Composable
private fun PantallaActividadesPreview() {
    MiFormacionCTMATheme {
        PantallaActividades()
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true,
    name = "Estado vacío"
)
@Composable
private fun PantallaActividadesVaciaPreview() {
    MiFormacionCTMATheme {
        PantallaActividades(
            actividades = emptyList()
        )
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true,
    name = "Casos límite"
)
@Composable
private fun PantallaActividadesCasosLimitePreview() {
    MiFormacionCTMATheme {

        val actividades = listOf(
            ActividadFormativa(
                id = "TEST-01",
                titulo = "Título extremadamente largo para comprobar cómo se comporta la tarjeta cuando la actividad tiene mucho texto",
                descripcion = "Descripción utilizada para comprobar el comportamiento visual de la tarjeta.",
                progreso = 0,
                diasRestantes = 5,
                prioridad = "Alta"
            ),
            ActividadFormativa(
                id = "TEST-02",
                titulo = "Actividad completada",
                descripcion = "Actividad utilizada para comprobar el progreso máximo.",
                progreso = 100,
                diasRestantes = 0,
                prioridad = "Media"
            )
        )

        PantallaActividades(
            actividades = actividades
        )
    }
}