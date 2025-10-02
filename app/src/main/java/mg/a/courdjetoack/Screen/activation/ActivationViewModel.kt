package mg.a.courdjetoack.Screen.activation

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch


private val Context.dataStore by preferencesDataStore("app_prefs")

class ActivationViewModel(application: Application) : AndroidViewModel(application) {

    private val dataStore = application.dataStore
    private val IS_ACTIVATED = booleanPreferencesKey("is_activated")

    val isActivated = dataStore.data.map { prefs ->
        prefs[IS_ACTIVATED] ?: false
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), false)

    fun validateKey(input: String): Boolean {
        return input == "ABC-123-XYZ"
    }

    fun activateApp() {
        viewModelScope.launch {
            dataStore.edit { it[IS_ACTIVATED] = true }
        }
    }
}