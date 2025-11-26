package com.example.weatherapp.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weatherapp.R
import com.example.weatherapp.presentation.components.Loading
import com.example.weatherapp.presentation.components.NetworkImage
import com.example.weatherapp.utils.roundTemp
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CurrentDayScreen(viewModel: WeatherCurrentDayViewModel = viewModel()) {

    val weather by viewModel.currentWeather.collectAsStateWithLifecycle(null)
    val stateUI by viewModel.stateLoadCurrentWeather.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    var isRefreshing by remember { mutableStateOf(false) }
    val state = rememberPullToRefreshState()
    val scope = rememberCoroutineScope()

    LaunchedEffect(isRefreshing) {
        if (isRefreshing) {
            isRefreshing = false
            state.animateToHidden()
        }
    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState
            ) { data ->
                Snackbar(
                    modifier = Modifier.padding(16.dp),
                ) {
                    Text(data.visuals.message)
                }
            }
        },
        contentWindowInsets = WindowInsets(0.dp)
    ) {
        innerPadding->

        when(stateUI.contentState) {
            is LoadCurrentWeatherState.Loading -> {
                Loading()
            }
            is LoadCurrentWeatherState.Success -> {
                LaunchedEffect(stateUI.contentState) {
                    scope.launch {
                        viewModel.handleEvent(WeatherUiEvent.LoadCurrentWeatherSetIdleState)
                    }
                }
            }
            is LoadCurrentWeatherState.Error -> {
                val msgErr = stringResource(id = R.string.error_load_weather)
                LaunchedEffect(stateUI.contentState) {
                    scope.launch {
                        snackbarHostState.showSnackbar(msgErr)
                    }
                }
            }
            else -> {}
        }

        PullToRefreshBox(
            state = state,
            isRefreshing = isRefreshing,
            onRefresh = {
                viewModel.handleEvent(WeatherUiEvent.LoadCurrentWeather)
                isRefreshing = true
            }
        ) {
            LazyColumn (
                modifier = Modifier.padding(innerPadding).fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            )
            {
                weather?.let {
                    item {
                        Row {
                            Text(
                                "${stringResource(id = R.string.city)} :",
                                fontWeight = FontWeight.Bold
                            )
                            Text(it.name)
                        }
                    }
                    item {
                        Row {
                            Text(
                                "${stringResource(id = R.string.temperature)} :",
                                fontWeight = FontWeight.Bold
                            )
                            Text(it.tempC.roundTemp())

                        }
                    }
                    item {
                        Row {
                            Text(
                                "${stringResource(id = R.string.feelslike)} :",
                                fontWeight = FontWeight.Bold
                            )
                            Text(it.feelslikeC.roundTemp())
                        }
                    }
                    item {
                        Text(it.text)
                    }
                    item {
                        NetworkImage("https:${it.icon}", "", 50, 50)
                    }
                }
                item {
                    when(stateUI.contentState){
                        is LoadCurrentWeatherState.Error -> {
                            ErrorLoadWeatherCurrentDay(innerPadding, viewModel) }
                        else -> {}
                    }
                }
            }
        }
    }
}

@Composable
private fun ErrorLoadWeatherCurrentDay(innerPadding: PaddingValues,viewModel: WeatherCurrentDayViewModel) {
    Column (Modifier.padding(innerPadding).fillMaxSize()){
        Row(
            Modifier.padding(start = 15.dp, end = 15.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(stringResource(id = R.string.failed_load), color = Color.Gray)
            TextButton({
                viewModel.handleEvent(WeatherUiEvent.LoadCurrentWeather)
            }) {
                Text(stringResource(id = R.string.update), fontSize = 15.sp, color = Color.Blue.copy(alpha =.5f))
            }
        }
    }
}
