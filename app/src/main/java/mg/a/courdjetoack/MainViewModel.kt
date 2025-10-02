package mg.a.courdjetoack

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class MainViewModel : ViewModel() {
    private val _currentRoute = MutableStateFlow("horloge")
    val currentRoute: StateFlow<String> = _currentRoute

    fun updateCurrentRoute(route: String) {
        _currentRoute.value = route
    }
}