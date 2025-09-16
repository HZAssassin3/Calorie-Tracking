package com.example.kalorikitabi.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.kalorikitabi.model.Besin
import com.example.kalorikitabi.roomDB.BesinDatabase
import kotlinx.coroutines.launch

class BesinDetayViewModel(application: Application) : AndroidViewModel(application) {
    val besinLiveData = MutableLiveData<Besin?>() // Nullable yapın

    fun roomVerisiniAl(uuid: Int) {
        viewModelScope.launch {
            try {
                val dao = BesinDatabase(getApplication()).besinDao()
                val besin = dao.getBesin(uuid)
                besinLiveData.value = besin // Artık null olabilir
            } catch (e: Exception) {
                besinLiveData.value = null
                // Hata loglayabilirsiniz
            }
        }
    }
}