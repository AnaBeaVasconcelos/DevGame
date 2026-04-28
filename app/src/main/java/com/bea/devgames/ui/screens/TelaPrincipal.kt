package com.bea.devgames.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.bea.devgames.model.Jogo
import com.bea.devgames.ui.components.CardJogo


@Composable
fun TelaPrincipal(
    navController: NavController
) {
    val jogos = listOf(
        Jogo(
            titulo = "Adivinhe o Número",
            descricao = "Aprenda Variáveis, if/else e Random",
            rota = "adivinhe_numero"
        ),
        Jogo(
            titulo = "Pedra, Papel e Tesoura",
            descricao = "Aprenda when, enum e regras de negócio",
            rota = "pedra_papel_tesoura"
        ),
        Jogo(
            titulo = "Quiz",
            descricao = "Aprenda listas, data class e score",
            rota = "jogo_quiz"
        ),
        Jogo(
            titulo = "Jogo da Memória",
            descricao = "Aprenda listas mutáveis e matching",
            rota = "jogo_memoria"
        ),
        Jogo(
            titulo = "Batalha de Clique",
            descricao = "Aprenda timer e eventos rápidos",
            rota = "batalhe_clique"
        ),
        Jogo(
            titulo = "Jogo da Reação",
            descricao = "Aprenda delay, tempo e coroutines",
            rota = "jogo_reacao"
        )
    )

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                Text(
                    text = "Dev Games",
                    style = MaterialTheme.typography.headlineMedium
                )

                Spacer(modifier = Modifier.padding(8.dp))

                Text(
                    text = "Aprenda programação jogando 🎮",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp),

            contentPadding = PaddingValues(
                bottom = 24.dp
            )
        ) {
            items(jogos) { jogo ->
                CardJogo(
                    jogo = jogo,
                    onClick = {
                        navController.navigate(jogo.rota)
                    }
                )
            }
        }

    }
}