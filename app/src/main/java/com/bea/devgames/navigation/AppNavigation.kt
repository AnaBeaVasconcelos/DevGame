package com.bea.devgames.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.bea.devgames.ui.screens.AdivinheNumeroTela
import com.bea.devgames.ui.screens.BatalheCliqueTela
import com.bea.devgames.ui.screens.JogoMemoriaTela
import com.bea.devgames.ui.screens.JogoReacaoTela
import com.bea.devgames.ui.screens.PedraPapelTesouraTela
import com.bea.devgames.ui.screens.QuizTela
import com.bea.devgames.ui.screens.TelaPrincipal


@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ){
        composable("home"){
            TelaPrincipal(navController = navController)
        }

        composable("adivinhe_numero"){
            AdivinheNumeroTela(navController = navController)
        }

        composable("pedra_papel_tesoura"){
            PedraPapelTesouraTela(navController = navController)
        }

        composable("jogo_quiz"){
            QuizTela(navController = navController)
        }

        composable("jogo_memoria"){
            JogoMemoriaTela(navController = navController)
        }

        composable("batalhe_clique"){
            BatalheCliqueTela(navController = navController)
        }

        composable("jogo_reacao"){
            JogoReacaoTela(navController = navController)
        }
    }
}











