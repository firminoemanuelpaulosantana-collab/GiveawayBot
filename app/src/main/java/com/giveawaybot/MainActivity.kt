package com.giveawaybot

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.content.Context
import android.content.ClipData
import android.content.ClipboardManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { GiveawayApp() }
    }
}

val Bg = Color(0xFF101018)
val Panel = Color(0xFF1C1B29)
val Purple = Color(0xFF9B7BFF)
val White = Color(0xFFF5F3FF)

@Composable
fun GiveawayApp() {
    val context = LocalContext.current
    var link by remember { mutableStateOf("") }
    var message by remember {
        mutableStateOf("Estou a participar! Boa sorte a todos 🍀")
    }
    var friends by remember { mutableStateOf("@amigo1 @amigo2") }
    var count by remember { mutableIntStateOf(0) }
    var status by remember { mutableStateOf("Bem-vindo ao Giveaway Bot!") }

    val comment = listOf(message, friends)
        .filter { it.isNotBlank() }
        .joinToString(" ")

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Purple,
            background = Bg,
            surface = Panel,
            onSurface = White
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Bg
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    "GIVEAWAY BOT",
                    color = Purple,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Black
                )

                Text(
                    "O teu assistente de sorteios Instagram",
                    color = White
                )

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Panel
                    )
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("PARTICIPAÇÕES", color = Purple)
                        Text(
                            "$count / 200",
                            color = White,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold
                        )
                        LinearProgressIndicator(
                            progress = { count / 200f },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                Text("LINK DO SORTEIO", color = Purple)

                OutlinedTextField(
                    value = link,
                    onValueChange = { link = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("Link da publicação Instagram")
                    }
                )

                Text("O TEU COMENTÁRIO", color = Purple)

                OutlinedTextField(
                    value = message,
                    onValueChange = { message = it },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 2
                )

                Text("AMIGOS PARA MARCAR", color = Purple)

                OutlinedTextField(
                    value = friends,
                    onValueChange = { friends = it },
                    modifier = Modifier.fillMaxWidth()
                )

                Button(
                    onClick = {
                        val clipboard =
                            context.getSystemService(
                                Context.CLIPBOARD_SERVICE
                            ) as ClipboardManager

                        clipboard.setPrimaryClip(
                            ClipData.newPlainText(
                                "Comentário",
                                comment
                            )
                        )

                        status = "Comentário copiado!"
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("COPIAR COMENTÁRIO")
                }

                OutlinedButton(
                    onClick = {
                        val uri = Uri.parse(link)

                        if (uri.scheme == "https" &&
                            uri.host == "www.instagram.com"
                        ) {
                            context.startActivity(
                                Intent(Intent.ACTION_VIEW, uri)
                            )
                            status = "Publicação aberta!"
                        } else {
                            status = "Insere um link válido do Instagram."
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("ABRIR SORTEIO")
                }

                Button(
                    onClick = {
                        if (count < 200) {
                            count++
                            status = "Participação registada!"
                        } else {
                            status = "Limite de 200 atingido."
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("REGISTAR PARTICIPAÇÃO")
                }

                OutlinedButton(
                    onClick = {
                        if (count > 0) count--
                        status = "Contador atualizado."
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("DESFAZER REGISTO")
                }

                Text(
                    status,
                    color = Purple,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "A publicação é confirmada manualmente no Instagram.",
                    color = White,
                    fontSize = 12.sp
                )
            }
        }
    }
}
