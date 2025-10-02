package mg.a.courdjetoack.Screen.activation

import android.widget.Toast
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivationScreen(onValidate: (String) -> Unit) {
    var key by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current
    val context = LocalContext.current

    // Animation pour le fond
    val infiniteTransition = rememberInfiniteTransition(label = "background")
    val animatedColor by infiniteTransition.animateColor(
        initialValue = Color(0xFF2D1B69),
        targetValue = Color(0xFF1F1347),
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "background_color"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        animatedColor,
                        Color(0xFF0D0221)
                    )
                )
            )
            .clickable { focusManager.clearFocus() }
    ) {
        // Éléments décoratifs
        FloatingShapes()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Header avec icône
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color(0xFF00F5FF),
                                Color(0xFF0080FF),
                                Color(0xFF2D1B69)
                            )
                        )
                    )
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = "Activation",
                    modifier = Modifier.size(48.dp),
                    tint = Color.White
                )
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Titre
            Text(
                text = "Activation Requise",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Description
            Text(
                text = "Entrez votre clé d'activation pour accéder à toutes les fonctionnalités de l'application",
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.8f),
                textAlign = TextAlign.Center,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Champ de saisie
            OutlinedTextField(
                value = key,
                onValueChange = { key = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                placeholder = {
                    Text(
                        "Clé d'activation",
                        color = Color.White.copy(alpha = 0.6f)
                    )
                },
                colors = TextFieldDefaults.outlinedTextFieldColors(

                    cursorColor = Color(0xFF00F5FF),
                    focusedBorderColor = Color(0xFF00F5FF),
                    unfocusedBorderColor = Color.White.copy(alpha = 0.3f),
                    focusedLabelColor = Color(0xFF00F5FF),
                    unfocusedLabelColor = Color.White.copy(alpha = 0.6f)
                ),
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Characters,
                    autoCorrect = false,
                    keyboardType = KeyboardType.Text
                ),
                trailingIcon = {
                    if (key.isNotBlank()) {
                        IconButton(
                            onClick = { key = "" }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Effacer",
                                tint = Color.White.copy(alpha = 0.6f)
                            )
                        }
                    }
                }
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Bouton de validation
            Button(
                onClick = {
                    if (key.isNotBlank()) {
                        focusManager.clearFocus()
                        onValidate(key)
                    } else {
                        Toast.makeText(
                            context,
                            "Veuillez entrer une clé d'activation",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF0080FF),
                    disabledContainerColor = Color(0xFF0080FF).copy(alpha = 0.5f)
                ),
                shape = RoundedCornerShape(12.dp),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 8.dp,
                    pressedElevation = 4.dp
                ),
                enabled = key.isNotBlank() && !isLoading
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = Color.White,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(
                        text = "Activer l'application",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Lien d'aide
            TextButton(
                onClick = {
                    // Ouvrir un dialogue d'aide ou une URL
                    Toast.makeText(
                        context,
                        "Contactez le support pour obtenir votre clé",
                        Toast.LENGTH_LONG
                    ).show()
                }
            ) {
                Text(
                    text = "Obtenir une clé d'activation",
                    color = Color(0xFF00F5FF),
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = "Info",
                    tint = Color(0xFF00F5FF),
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
private fun FloatingShapes() {
    val infiniteTransition = rememberInfiniteTransition(label = "floating_shapes")

    // Animation pour la première forme
    val offsetY1 by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 20f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "shape1"
    )

    // Animation pour la deuxième forme
    val offsetY2 by infiniteTransition.animateFloat(
        initialValue = 20f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "shape2"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        // Forme 1 (en haut à gauche)
        Box(
            modifier = Modifier
                .offset(x = (-50).dp, y = (100 + offsetY1).dp)
                .size(120.dp)
                .background(
                    color = Color(0xFF00F5FF).copy(alpha = 0.1f),
                    shape = CircleShape
                )
        )

        // Forme 2 (en haut à droite)
        Box(
            modifier = Modifier
                .offset(x = (300).dp, y = (50 + offsetY2).dp)
                .size(80.dp)
                .background(
                    color = Color(0xFF0080FF).copy(alpha = 0.1f),
                    shape = RoundedCornerShape(20.dp)
                )
        )

        // Forme 3 (en bas à gauche)
        Box(
            modifier = Modifier
                .offset(x = (50).dp, y = (500 + offsetY1).dp)
                .size(100.dp)
                .background(
                    color = Color(0xFF2D1B69).copy(alpha = 0.2f),
                    shape = RoundedCornerShape(25.dp)
                )
        )

        // Forme 4 (en bas à droite)
        Box(
            modifier = Modifier
                .offset(x = (250).dp, y = (600 + offsetY2).dp)
                .size(150.dp)
                .background(
                    color = Color(0xFF00D9FF).copy(alpha = 0.05f),
                    shape = CircleShape
                )
        )
    }
}