package com.psp.retrofit25

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.psp.retrofit25.service.ApiAlumnosService
import com.psp.retrofit25.service.ApiClient
import com.psp.retrofit25.ui.AlumnoViewModel
import com.psp.retrofit25.ui.AlumnoViewModelFactory
import com.psp.retrofit25.ui.theme.Retrofit25Theme


class MainActivity : AppCompatActivity() {

    private lateinit var alumnoViewModel: AlumnoViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        // Creamos una instancia del servicio:
        val servicio = ApiAlumnosService(ApiClient.instance)
        // Create ViewModel with factory
        val viewModelFactory = AlumnoViewModelFactory(servicio)
        alumnoViewModel = ViewModelProvider(this, viewModelFactory).get(AlumnoViewModel::class.java)
        // Observe users LiveData
        alumnoViewModel.alumnos.observe(this, Observer{
            alumnos ->
        })
        // Fetch alumnos
        alumnoViewModel.getUsuarios()


        enableEdgeToEdge()
        setContent {
            Retrofit25Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Retrofit25Theme {
        Greeting("Android")
    }
}

