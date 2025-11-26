package com.example.weatherapp.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.domain.models.WeatherCurrentDay
import com.example.weatherapp.domain.models.WeatherOneDay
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

sealed class WeatherOneDayUiEvent {
    data object LoadOneDayWeather: WeatherOneDayUiEvent()
    data object LoadOneDayWeatherSetIdleState: WeatherOneDayUiEvent()
}

sealed interface LoadOneDayWeatherState{
    object Idle: LoadOneDayWeatherState
    object Loading: LoadOneDayWeatherState
    object Success: LoadOneDayWeatherState
    data class Error(val error: String): LoadOneDayWeatherState
}

data class LoadOneDayWeatherUIState(
    val contentState: LoadOneDayWeatherState = LoadOneDayWeatherState.Idle
)

@HiltViewModel
class WeatherOneDayViewModel  @Inject constructor(
    private val weatherRepository: WeatherRepository,
): ViewModel() {
    private val _stateLoadOneDayWeather = MutableStateFlow<LoadOneDayWeatherUIState>(LoadOneDayWeatherUIState())
    val stateLoadOneDayWeather: StateFlow<LoadOneDayWeatherUIState> = _stateLoadOneDayWeather.asStateFlow()

    val oneDayWeather: Flow<WeatherOneDay?> = weatherRepository.getOneDayWeatherFromDB()

    fun handleEvent(event: WeatherOneDayUiEvent) = viewModelScope.launch {
        when (event) {
            is WeatherOneDayUiEvent.LoadOneDayWeather -> {
                getOneDayWeather()
            }

            is WeatherOneDayUiEvent.LoadOneDayWeatherSetIdleState -> {
                setIdleState()
            }
        }
    }

    private fun setIdleState() {
        _stateLoadOneDayWeather.update { it.copy(contentState = LoadOneDayWeatherState.Idle) }
    }

    private suspend fun getOneDayWeather() {
        _stateLoadOneDayWeather.update { it.copy(contentState = LoadOneDayWeatherState.Idle) }
        weatherRepository.getOneDayWeather().flowOn(Dispatchers.IO)
            .collectLatest { resources ->
                when (resources) {
                    is UIResources.Error -> withContext(Dispatchers.Main) {
                        _stateLoadOneDayWeather.update {
                            it.copy(
                                contentState = LoadOneDayWeatherState.Error(
                                    resources.message
                                )
                            )
                        }
                    }

                    is UIResources.Loading -> withContext(Dispatchers.Main) {
                        _stateLoadOneDayWeather.update { it.copy(contentState = LoadOneDayWeatherState.Loading) }
                    }

                    is UIResources.Success -> withContext(Dispatchers.Main) {
                        _stateLoadOneDayWeather.update {
                            it.copy(contentState = LoadOneDayWeatherState.Success)
                        }
                    }
                }
            }
    }

    init {
        handleEvent(WeatherOneDayUiEvent.LoadOneDayWeather)
    }

}