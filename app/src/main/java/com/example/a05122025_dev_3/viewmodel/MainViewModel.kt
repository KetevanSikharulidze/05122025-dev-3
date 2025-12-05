package com.example.a05122025_dev_3.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a05122025_dev_3.models.JokeState
import com.example.a05122025_dev_3.service.RetrofitClient
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _jokeState = MutableLiveData(JokeState(isLoading = false))
    val jokeState: LiveData<JokeState> = _jokeState
    fun fetchJoke() {
        _jokeState.value = JokeState(isLoading = true)
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getJokes()
                if (response.isSuccessful) {
                    val joke = response.body()
                    _jokeState.value = JokeState(
                        jokeText = joke?.value, isLoading = false
                    )
                } else {
                    _jokeState.value = JokeState(
                        isLoading = false,
                        error = "HTTP შეცდომა: ${response.code()}" // შეცდომის კოდის ჩვენება
                    )
                }
            } catch (e: Exception) {
                _jokeState.value = JokeState(
                    isLoading = false, error = e.message ?: "უცნობი შეცდომა"
                )

            }
        }
    }
}