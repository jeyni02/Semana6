package ni.edu.componentesbasicosapp.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ni.edu.componentesbasicosapp.R
import ni.edu.componentesbasicosapp.ui.components.Formulario

@Composable
fun AppScreen(
    darkMode: Boolean,
    onToggleTheme: () -> Unit
) {

    // 🎨 COLORES (dentro del mismo archivo)
    val backgroundColor = if (darkMode) Color(0xFF121212) else Color(0xFFF3E5F5)
    val cardColor = if (darkMode) Color(0xFF1E1E1E) else Color(0xFFE1BEE7)
    val textColor = if (darkMode) Color.White else Color(0xFF4A148C)

    var nombre by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("Escribe tu nombre ✨") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(20.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // 🌙 BOTÓN MODO
        Button(onClick = onToggleTheme) {
            Text(if (darkMode) "Modo Claro ☀️" else "Modo Oscuro 🌙")
        }

        Spacer(modifier = Modifier.height(10.dp))

        // 🟪 TARJETA PRINCIPAL
        Card(
            colors = CardDefaults.cardColors(containerColor = cardColor),
            elevation = CardDefaults.cardElevation(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Registro",
                    fontSize = 26.sp,
                    color = textColor
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = mensaje,
                    fontSize = 18.sp,
                    color = textColor
                )

                Spacer(modifier = Modifier.height(20.dp))

                Formulario(
                    nombre = nombre,
                    onNombreChange = { nombre = it },
                    onClick = {
                        mensaje = if (nombre.isNotBlank()) {
                            "Hola, $nombre "
                        } else {
                            "Ingresa tu nombre "
                        }
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 🖼️ IMAGEN
        Image(
            painter = painterResource(id = R.drawable.usuario),
            contentDescription = "Usuario",
            modifier = Modifier.size(120.dp)
        )
    }
}