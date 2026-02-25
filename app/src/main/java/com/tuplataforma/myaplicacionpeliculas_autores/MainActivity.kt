package com.tuplataforma.myaplicacionpeliculas_autores

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tuplataforma.myaplicacionpeliculas_autores.data.local.AppDatabase
import com.tuplataforma.myaplicacionpeliculas_autores.data.repository.ActorRepository
import com.tuplataforma.myaplicacionpeliculas_autores.data.repository.MovieRepository
import com.tuplataforma.myaplicacionpeliculas_autores.ui.screens.*
import com.tuplataforma.myaplicacionpeliculas_autores.ui.theme.MyAplicacionpeliculas_autoresTheme
import com.tuplataforma.myaplicacionpeliculas_autores.ui.viewmodel.ActorViewModel
import com.tuplataforma.myaplicacionpeliculas_autores.ui.viewmodel.ActorViewModelFactory
import com.tuplataforma.myaplicacionpeliculas_autores.ui.viewmodel.MovieViewModel
import com.tuplataforma.myaplicacionpeliculas_autores.ui.viewmodel.MovieViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val database = AppDatabase.getDatabase(this)
        val actorRepository = ActorRepository(database.actorDao())
        val movieRepository = MovieRepository(database.movieDao())
        
        enableEdgeToEdge()
        setContent {
            MyAplicacionpeliculas_autoresTheme {
                MovieAppNavigation(actorRepository, movieRepository)
            }
        }
    }
}

@Composable
fun MovieAppNavigation(
    actorRepository: ActorRepository,
    movieRepository: MovieRepository
) {
    val navController = rememberNavController()
    
    val actorViewModel: ActorViewModel = viewModel(
        factory = ActorViewModelFactory(actorRepository)
    )
    val movieViewModel: MovieViewModel = viewModel(
        factory = MovieViewModelFactory(movieRepository)
    )

    NavHost(navController = navController, startDestination = "actor_list") {
        composable("actor_list") {
            ActorListScreen(
                viewModel = actorViewModel,
                onActorClick = { actorId ->
                    navController.navigate("movie_list/$actorId")
                },
                onAddActorClick = {
                    navController.navigate("add_edit_actor/-1")
                }
            )
        }
        
        composable(
            route = "add_edit_actor/{actorId}",
            arguments = listOf(navArgument("actorId") { type = NavType.IntType })
        ) { backStackEntry ->
            val actorId = backStackEntry.arguments?.getInt("actorId")
            AddEditActorScreen(
                viewModel = actorViewModel,
                actorId = if (actorId == -1) null else actorId,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = "movie_list/{actorId}",
            arguments = listOf(navArgument("actorId") { type = NavType.IntType })
        ) { backStackEntry ->
            val actorId = backStackEntry.arguments?.getInt("actorId") ?: 0
            // Simplified: we could fetch actor name here or pass it. 
            // For now, let's just use a placeholder or pass it via route.
            MovieListScreen(
                viewModel = movieViewModel,
                actorId = actorId,
                actorName = "Actor $actorId", // Simplified
                onBack = { navController.popBackStack() },
                onAddMovieClick = {
                    navController.navigate("add_movie/$actorId")
                }
            )
        }

        composable(
            route = "add_movie/{actorId}",
            arguments = listOf(navArgument("actorId") { type = NavType.IntType })
        ) { backStackEntry ->
            val actorId = backStackEntry.arguments?.getInt("actorId") ?: 0
            AddMovieScreen(
                viewModel = movieViewModel,
                actorId = actorId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
