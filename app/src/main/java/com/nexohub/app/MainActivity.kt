package com.nexohub.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF090A0E)
private val Panel = Color(0xFF171920)
private val Red = Color(0xFFFF303D)
private val Muted = Color(0xFF9A9DA8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NexoApp() }
    }
}

@Composable
fun NexoApp() {
    var tab by remember { mutableStateOf("Início") }
    var selected by remember { mutableStateOf("NEXO HUB") }
    MaterialTheme(colorScheme = darkColorScheme(
        primary = Red, background = Bg, surface = Panel,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Scaffold(
            containerColor = Bg,
            bottomBar = {
                NavigationBar(containerColor = Panel) {
                    listOf("Início", "Jogos", "Ferramentas", "Perfil").forEach { item ->
                        NavigationBarItem(
                            selected = tab == item,
                            onClick = { tab = item },
                            icon = {
                                Icon(
                                    when(item) {
                                        "Início" -> Icons.Default.Home
                                        "Jogos" -> Icons.Default.SportsEsports
                                        "Ferramentas" -> Icons.Default.Build
                                        else -> Icons.Default.Person
                                    }, contentDescription = item
                                )
                            },
                            label = { Text(item, fontSize = 10.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Red, indicatorColor = Color(0xFF3A1B22),
                                selectedTextColor = Color.White, unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("NEXO", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Black)
                            Text("H U B  •  GAMING CENTER", color = Red, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        }
                        Icon(Icons.Default.NotificationsNone, null, tint = Color.White)
                    }
                }
                item {
                    when(tab) {
                        "Início" -> {
                            Text("Bem-vindo de volta.", color = Muted, fontSize = 14.sp)
                            Text("Sua central gamer.", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(4.dp))
                            Box(Modifier.fillMaxWidth().background(
                                androidx.compose.ui brushGradient(),
                                RoundedCornerShape(22.dp)
                            ).padding(20.dp)) {
                                Column {
                                    Text("NEXO HUB", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                    Text("SEU UNIVERSO GAMER", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Black)
                                    Text("Organize seus jogos em um só lugar.", color = Color(0xFFE6DADD), fontSize = 12.sp)
                                    Spacer(Modifier.height(14.dp))
                                    Button(onClick = { tab = "Jogos" }, colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Bg)) {
                                        Text("VER MEUS JOGOS")
                                    }
                                }
                            }
                        }
                        "Jogos" -> {
                            Text("Biblioteca de jogos", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                            Text("Atalhos demonstrativos. A integração para abrir apps será adicionada na próxima etapa.", color = Muted, fontSize = 12.sp)
                            listOf("Minecraft", "Free Fire", "Adicionar jogo").forEach { game ->
                                HubRow(game, if (game == "Adicionar jogo") Icons.Default.Add else Icons.Default.SportsEsports) { selected = game }
                            }
                        }
                        "Ferramentas" -> {
                            Text("Ferramentas", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                            listOf("Informações do dispositivo", "Armazenamento", "Bateria", "Personalização").forEach {
                                HubRow(it, Icons.Default.Tune) { selected = it }
                            }
                            Text("Os indicadores avançados serão conectados às APIs do Android nas próximas versões.", color = Muted, fontSize = 12.sp)
                        }
                        else -> {
                            Text("Perfil gamer", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                            HubRow("Jogador NEXO", Icons.Default.Person) { selected = "Jogador NEXO" }
                            Text("Seu perfil e suas estatísticas poderão ser personalizados aqui.", color = Muted, fontSize = 12.sp)
                        }
                    }
                }
                if (tab == "Início") {
                    item {
                        Text("PAINEL DO DISPOSITIVO", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            StatCard("STATUS", "Pronto", Modifier.weight(1f))
                            StatCard("MODO", "Gamer", Modifier.weight(1f))
                        }
                    }
                    item {
                        Text("ACESSO RÁPIDO", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        HubRow("Biblioteca de jogos", Icons.Default.SportsEsports) { tab = "Jogos" }
                        HubRow("Ferramentas Android", Icons.Default.Build) { tab = "Ferramentas" }
                    }
                }
                item { Text("NEXO HUB  •  VERSÃO 1.0", color = Color(0xFF626570), fontSize = 10.sp, modifier = Modifier.fillMaxWidth(), textAlign = androidx.compose.ui.text.style.TextAlign.Center) }
            }
        }
    }
}

@Composable
fun HubRow(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 5.dp)
            .background(Panel, RoundedCornerShape(15.dp))
            .clickable { onClick() }.padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = Red)
        Spacer(Modifier.width(13.dp))
        Text(title, color = Color.White, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
        Icon(Icons.Default.ChevronRight, null, tint = Muted)
    }
}

@Composable
fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier.background(Panel, RoundedCornerShape(15.dp)).padding(15.dp)) {
        Text(label, color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(5.dp))
        Text(value, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
    }
}

private fun androidx.compose.ui.brushGradient() = androidx.compose.ui.graphics.Brush.linearGradient(
    listOf(Color(0xFF8F1022), Color(0xFF2B101A), Color(0xFF171920))
)
