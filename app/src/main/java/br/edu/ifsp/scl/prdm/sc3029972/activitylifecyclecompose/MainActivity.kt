package br.edu.ifsp.scl.prdm.sc3029972.activitylifecyclecompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import br.edu.ifsp.scl.prdm.sc3029972.activitylifecyclecompose.ui.theme.ActivityLifecycleComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ActivityLifecycleComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen( modifier: Modifier = Modifier, mainViewModel: MainViewModel = viewModel()) {
   // nesse aqui o estado passa a ter dependencia do ciclo de vida de quem
    //criou o objeto
    //então aqui a mainScreen cria o objeto
    //se a main screen morrer morre tudo
    //val uiState by mainViewModel.uiState.collectAsStateWithLifecycle()
    val uiState by mainViewModel.uiState.collectAsState()

    Column(
       modifier = modifier.fillMaxSize()
   ) {
       TextField(
           value = uiState.name,
           label = {
               Text(
                   text = "Name"
               )
           },
           keyboardOptions = KeyboardOptions(
               keyboardType = KeyboardType.Text
           ),
           modifier = Modifier.fillMaxWidth(),
           onValueChange = { nomeParam -> mainViewModel.updateName(nomeParam) },
       )

       TextField(
           value = uiState.age.toString(),
           label = {
               Text(
                   text = "Age"
               )
           },
           keyboardOptions = KeyboardOptions(
               keyboardType = KeyboardType.Number
           ),
           modifier = Modifier.fillMaxWidth(),
           onValueChange = {
               mainViewModel.updateAge(it.toIntOrNull())
           },
       )

   }

}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    ActivityLifecycleComposeTheme {
        MainScreen()
    }
}