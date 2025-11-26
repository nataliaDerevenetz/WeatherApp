package com.example.weatherapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.domain.models.WeatherThreeDays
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

sealed class WeatherThreeDaysUiEvent {
    data object LoadThreeDaysWeather: WeatherThreeDaysUiEvent()
    data object LoadThreeDaysWeatherSetIdleState: WeatherThreeDaysUiEvent()
}

sealed interface LoadThreeDaysWeatherState{
    object Idle: LoadThreeDaysWeatherState
    object Loading: LoadThreeDaysWeatherState
    object Success: LoadThreeDaysWeatherState
    data class Error(val error: String): LoadThreeDaysWeatherState
}

data class LoadThreeDaysWeatherUIState(
    val contentState: LoadThreeDaysWeatherState = LoadThreeDaysWeatherState.Idle
)

@HiltViewModel
class WeatherThreeDaysViewModel  @Inject constructor(
    private val weatherRepository: WeatherRepository,
): ViewModel() {
    private val _stateLoadThreeDaysWeather = MutableStateFlow<LoadThreeDaysWeatherUIState>(LoadThreeDaysWeatherUIState())
    val stateLoadThreeDaysWeather: StateFlow<LoadThreeDaysWeatherUIState> = _stateLoadThreeDaysWeather.asStateFlow()

    val threeDaysWeather: Flow<WeatherThreeDays?> = weatherRepository.getThreeDaysWeatherFromDB()


    fun handleEvent(event: WeatherThreeDaysUiEvent) = viewModelScope.launch {
        when (event) {
            is WeatherThreeDaysUiEvent.LoadThreeDaysWeather -> {
                getThreeDaysWeather()
            }

            is WeatherThreeDaysUiEvent.LoadThreeDaysWeatherSetIdleState -> {
                setIdleState()
            }
        }
    }

    private fun setIdleState() {
        _stateLoadThreeDaysWeather.update { it.copy(contentState = LoadThreeDaysWeatherState.Idle) }
    }

    private suspend fun getThreeDaysWeather() {
        _stateLoadThreeDaysWeather.update { it.copy(contentState = LoadThreeDaysWeatherState.Idle) }
        weatherRepository.getThreeDaysWeather().flowOn(Dispatchers.IO)
            .collectLatest { resources ->
                when (resources) {
                    is UIResources.Error -> withContext(Dispatchers.Main) {
                        _stateLoadThreeDaysWeather.update {
                            it.copy(
                                contentState = LoadThreeDaysWeatherState.Error(
                                    resources.message
                                )
                            )
                        }
                    }

                    is UIResources.Loading -> withContext(Dispatchers.Main) {
                        _stateLoadThreeDaysWeather.update { it.copy(contentState = LoadThreeDaysWeatherState.Loading) }
                    }

                    is UIResources.Success -> withContext(Dispatchers.Main) {
                        _stateLoadThreeDaysWeather.update {
                            it.copy(contentState = LoadThreeDaysWeatherState.Success)
                        }
                    }
                }
            }
    }


    init {
        handleEvent(WeatherThreeDaysUiEvent.LoadThreeDaysWeather)
    }

}