package com.app.riveexample

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import app.rive.Fit
import app.rive.Result
import app.rive.Rive
import app.rive.RiveFileSource
import app.rive.ViewModelSource
import app.rive.rememberArtboardResult
import app.rive.rememberRiveFile
import app.rive.rememberRiveWorker
import app.rive.rememberStateMachineResult
import app.rive.rememberViewModelInstanceResult

@Composable
fun ScreenButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    val worker = rememberRiveWorker()
    val fileResult = rememberRiveFile(
        source = RiveFileSource.RawRes.from(resId = R.raw.warrior_anime),
        riveWorker = worker
    )
    val artboardResult = fileResult.andThen { file ->
        rememberArtboardResult(
            file = file,
            artboardName = "Artboard 1"
        )
    }
    val stateMachineResult = artboardResult.andThen { artboard ->
        rememberStateMachineResult(
            artboard = artboard,
            stateMachineName = "State Machine 1"
        )
    }
    val viewModelInstanceResult = fileResult.andThen { file ->
        rememberViewModelInstanceResult(
            file = file,
            source = ViewModelSource.Named(viewModelName = "ViewModel1").defaultInstance()
        )
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when {
            fileResult is Result.Success && artboardResult is Result.Success && stateMachineResult is Result.Success -> {
                val viewModelInstance = (viewModelInstanceResult as? Result.Success)?.value
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(16.dp)
                ) {
                    Rive(
                        file = fileResult.value,
                        artboard = artboardResult.value,
                        stateMachine = stateMachineResult.value,
                        viewModelInstance = viewModelInstance,
                        fit = Fit.Contain(),
                        modifier = Modifier.size(200.dp, 200.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = {
                            viewModelInstance?.let { vm ->
                                try {
                                    vm.fireTrigger("fight")
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                }
                            }
                            onClick()
                        },
                        modifier = Modifier.padding(8.dp)
                    ) {
                        Text(text = "fight")
                    }
                }
            }

            fileResult is Result.Error -> {
                Text(text = "Error: ${fileResult.throwable.localizedMessage}")
            }

            artboardResult is Result.Error -> {
                Text(text = "Error: ${artboardResult.throwable.localizedMessage}")
            }

            stateMachineResult is Result.Error -> {
                Text(text = "Error: ${stateMachineResult.throwable.localizedMessage}")
            }

            else -> {
                Text(text = "Loading...")
            }
        }
    }
}
