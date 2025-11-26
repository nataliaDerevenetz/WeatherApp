package com.example.weatherapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.domain.models.WeatherCurrentDay
import com.example.weatherapp.domain.repository.WeatherRepository
import com.example.weatherapp.utils.UIResources
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

sealed class WeatherUiEvent {
    data object LoadCurrentWeather: WeatherUiEvent()
    data object LoadCurrentWeatherSetIdleState: WeatherUiEvent()
}

sealed interface LoadCurrentWeatherState{
    object Idle: LoadCurrentWeatherState
    object Loading: LoadCurrentWeatherState
    object Success: LoadCurrentWeatherState
    data class Error(val error: String): LoadCurrentWeatherState
}

data class LoadCurrentWeatherUIState(
    val contentState: LoadCurrentWeatherState = LoadCurrentWeatherState.Idle
)

@HiltViewModel
class WeatherCurrentDayViewModel  @Inject constructor(
    private val weatherRepository: WeatherRepository,
): ViewModel() {

    private val _stateLoadCurrentWeather = MutableStateFlow<LoadCurrentWeatherUIState>(LoadCurrentWeatherUIState())
    val stateLoadCurrentWeather: StateFlow<LoadCurrentWeatherUIState> = _stateLoadCurrentWeather.asStateFlow()

    val currentWeather: Flow<WeatherCurrentDay?> = weatherRepository.getCurrentWeatherFromDB()

    fun handleEvent(event: WeatherUiEvent) = viewModelScope.launch {
        when (event) {
            is WeatherUiEvent.LoadCurrentWeather -> {
                getCurrentWeather()
            }

           is WeatherUiEvent.LoadCurrentWeatherSetIdleState -> {
               setIdleState()
           }
        }
    }

    private fun setIdleState() {
        _stateLoadCurrentWeather.update { it.copy(contentState = LoadCurrentWeatherState.Idle) }
    }

    private suspend fun getCurrentWeather() {
        _stateLoadCurrentWeather.update { it.copy(contentState = LoadCurrentWeatherState.Idle) }
        weatherRepository.getCurrentWeather().flowOn(Dispatchers.IO)
            .collectLatest { resources ->
                when (resources) {
                    is UIResources.Error -> withContext(Dispatchers.Main) {
                        _stateLoadCurrentWeather.update {
                            it.copy(
                                contentState = LoadCurrentWeatherState.Error(
                                    resources.message
                                )
                            )
                        }
                    }

                    is UIResources.Loading -> withContext(Dispatchers.Main) {
                        _stateLoadCurrentWeather.update { it.copy(contentState = LoadCurrentWeatherState.Loading) }
                    }

                    is UIResources.Success -> withContext(Dispatchers.Main) {
                        _stateLoadCurrentWeather.update {
                            it.copy(contentState = LoadCurrentWeatherState.Success)
                        }
                    }
                }
            }
    }

    init {
         handleEvent(WeatherUiEvent.LoadCurrentWeather)
    }
}