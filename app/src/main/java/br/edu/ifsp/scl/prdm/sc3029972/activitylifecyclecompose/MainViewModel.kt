package br.edu.ifsp.scl.prdm.sc3029972.activitylifecyclecompose

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

//sobre view model:
// a UI não se preocupa com guardar o estado das coisas
// o viewModel, que tem ciclo de vida, salva as coisas
// o viewModel não faz parte do compose
// não consigo usar funções composable fora de funções composable
// a unica função que chama coisas não composeable em contexto composable ou vice versa é o set content
// a função do viewModel ja é ser um "by remember" por sí so


//pode usar a androidViewModel também mas é melhor usar a ViewModel
class MainViewModel: ViewModel() {
    var name by mutableStateOf("")
        private set

    // nesse caso tanto o get como o set são privados
    // private var age by mutableIntStateOf(0)

    //usamos nesse formato para não expor a alteração das variaveis pra fora
    var age by mutableIntStateOf(0)
        private set

    //o metodo set ja exite e é privado assim preciso de outro nome (update)
    fun updateName(name: String){
        this.name = name
    }

    fun updateAge(age: Int?){
        this.age = age ?: 0
    }


}