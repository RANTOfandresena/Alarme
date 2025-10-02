package mg.a.courdjetoack.component

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import mg.a.courdjetoack.ui.theme.CourdJetoackTheme


@Composable
fun Formulaire() {
    var text by remember { mutableStateOf("") }
    var displayedText by remember { mutableStateOf("") }
    var scale by remember { mutableStateOf(1f) }
    var rotation by remember { mutableStateOf(0f) }

    val keyboardController = LocalSoftwareKeyboardController.current
    val transformableState = rememberTransformableState { zoomChange, rotationChange, _ ->
        scale *= zoomChange
        rotation += (rotationChange.x + rotationChange.y)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .imePadding(),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize(0.8f)
                .pointerInput(Unit) {
                    detectVerticalDragGestures { _, dragAmount ->
                        if (dragAmount > 0f) {
                            displayedText = "..."
                        }
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = displayedText.ifEmpty { "..." },
                fontSize = (24 * scale).sp,
                modifier = Modifier
                    .graphicsLayer(
                        scaleX = scale,
                        scaleY = scale,
                        rotationZ = rotation
                    )
                    .transformable(transformableState)

            )
        }

        TextField(
            value = text,
            onValueChange = {nvlText->
                text = nvlText

            },
            placeholder = { Text("Entrez un texte") },
            modifier = Modifier
                .fillMaxWidth(),
            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    displayedText = text
                    text = ""
                    keyboardController?.hide()
                }
            )
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun FormulairePreview() {
    CourdJetoackTheme {
        Formulaire()
    }
}