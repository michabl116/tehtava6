package com.example.eduskunta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.eduskunta.data.api.ApiClient
import com.example.eduskunta.data.db.MpDatabase
import com.example.eduskunta.data.repository.MpRepository
import com.example.eduskunta.ui.theme.list.MpListScreen
import com.example.eduskunta.ui.theme.detail.MpDetailScreen
import com.example.eduskunta.ui.theme.detail.MpDetailScreen
import com.example.eduskunta.viewmodel.MpViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Crear la base de datos Room
        val db = Room.databaseBuilder(
            applicationContext,
            MpDatabase::class.java,
            "mps.db"
        ).build()

        // Crear el repositorio
        val repository = MpRepository(ApiClient.api, db.mpDao())

        // Crear el ViewModel
        val viewModel: MpViewModel by viewModels {
            object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return MpViewModel(repository) as T
                }
            }
        }

        setContent {
            MaterialTheme {
                Surface {
                    AppNavigation(viewModel)
                }
            }
        }
    }
}

@Composable
fun AppNavigation(viewModel: MpViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "list") {

        composable("list") {
            val mps by viewModel.mps.collectAsState()

            MpListScreen(
                mps = mps,
                onSelect = { mpId ->
                    navController.navigate("detail/$mpId")
                }
            )
        }

        composable("detail/{mpId}") { backStackEntry ->
            val mpId = backStackEntry.arguments?.getString("mpId")?.toInt() ?: 0

            val mps by viewModel.mps.collectAsState()
            val mp = mps.find { it.personNumber == mpId }

            val ratings by viewModel.ratingsFor(mpId).collectAsState(initial = emptyList())

            if (mp != null) {
                MpDetailScreen(
                    mp = mp,
                    ratings = ratings,
                    onAddRating = { positive, comment ->
                        viewModel.addRating(mpId, positive, comment)
                    }
                )
            }
        }
    }
}
