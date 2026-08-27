package br.edu.ifsp.scl.prdm.sc3029972.activitylifecyclecompose

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

//sobre view model:
// a UI não se preocupa com guardar o estado das coisas
// o viewModel, que tem ciclo de vida, salva as coisas
// o viewModel não faz parte do compose
// não consigo usar funções composable fora de funções composable
// a unica função que chama coisas não composeable em contexto composable ou vice versa é o set content
// a função do viewModel ja é ser um "by remember" por sí so


//pode usar a androidViewModel também mas é melhor usar a ViewModel
class MainViewModel(val savedStateHandle: SavedStateHandle): ViewModel() {

    //funciona como um enumeration
    // pra guradar constantes
    //é um singleton interno a classe
    private companion object{
        const val USER_KEY="user"
    }



    //isso garante que as modificações do estado mutavel _uiState estejam apenas aqui dentro
    // o uiState esta exposto mas só posso usar o get nele pq ele não é mutable
    private val _uiState = MutableStateFlow(savedStateHandle[USER_KEY] ?: User())
    val uiState: StateFlow<User> = _uiState.asStateFlow()

    val x = mutableStateOf("")
    //o mutableStateOf faz parte do compose
    //o  viewModel é intermediario
    // se não utilizar o stateFlow a troca de compose pra outar linguagem fica insano
    //o stateFlow faz parte da biblioteca de corrotina
    // se tiver que tirar o compose vai ser só na view e não no viewmodel
    // se eu tenho ctz que o projeto é compose sempre pode usar o mutableState of
    // a mudança é só pra dividir responsabilidade


    /*var name by mutableStateOf("")
        private set*/

    // nesse caso tanto o get como o set são privados
    // private var age by mutableIntStateOf(0)

    //usamos nesse formato para não expor a alteração das variaveis pra fora
    /*var age by mutableIntStateOf(0)
        private set*/

    //o metodo set ja exite e é privado assim preciso de outro nome (update)
    fun updateName(name: String){
        //this.name = name

        //copy retorna uma copia do objeto user e atualiza a
        //variavel _uiState (que contem o meu objeto User)
        //para ser essa copia, ai ele atualiza só exatamente o que eu pedi
        //pra ele atualizar
        _uiState.update { it.copy(name = name)  }

        //essa linha guarda os dados da instancia se meu processo morrer
        savedStateHandle[USER_KEY] = _uiState.value.copy(name = name)
    }

    fun updateAge(age: Int?){
        //this.age = age ?: 0

        //é a mesma coisa do que usar o copy
        //do que fica terrivel de gerenciar quando eu to
        //usando um monte de parametro
        _uiState.update {
            User(name = it.name, age = age?: 0)
        }
        //como pode ser que o objeto de cima seja atualizado antes do de baixo
        //é foda, não entendi, melhor ouvir a explicação na gravação depois

        //use desse jeito se possível.
        savedStateHandle[USER_KEY] =
            (savedStateHandle[USER_KEY] as? User)?.copy(age = age?: 0) ?: User(age = age?: 0)
    }


}