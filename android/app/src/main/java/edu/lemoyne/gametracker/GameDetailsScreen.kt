package edu.lemoyne.gametracker


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import edu.lemoyne.gametracker.ui.theme.AuraColors
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.draw.clip

@Composable
fun GameDetailsScreen(
    game: Game?,
    isLoading: Boolean,
    errorMessage: String?,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(
                    Color(0xFF7a2323),
                    AuraColors.Background
                ),
                center = androidx.compose.ui.geometry.Offset(180f, 0f),
                radius = 100f
            )
            )
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onBack,
            colors = ButtonDefaults.textButtonColors(
                contentColor = AuraColors.Accent
            )
        ) {
            Text(
                "Back to Games",
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "GAME DETAILS",
            color = AuraColors.Muted,
            style = MaterialTheme.typography.labelSmall,
            letterSpacing = 2.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (isLoading) {
            Box(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {

                CircularProgressIndicator(color = AuraColors.Accent)
            }
        } else if (errorMessage != null) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        } else if (game != null) {

            if (!game.img_url.isNullOrBlank()) {

                AsyncImage(
                    model = game.img_url,
                    contentDescription = "${game.title} cover",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(20.dp))
            }

            Text(
                text = game.title,
                style = MaterialTheme.typography.headlineLarge,
                color = AuraColors.Text,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            val platformColor = when {
                game.platform.contains("Xbox", ignoreCase = true) ->
                    AuraColors.Xbox

                game.platform.contains("PlayStation", ignoreCase = true) ->
                    AuraColors.PlayStation

                game.platform.contains("Nintendo", ignoreCase = true) ->
                    AuraColors.Nintendo

                game.platform.contains("PC", ignoreCase = true) ->
                    AuraColors.PC

                else -> AuraColors.Accent
            }

            Surface(
                color = platformColor.copy(alpha = 0.15f),
                shape = CircleShape
            ) {
                Text(
                    text = game.platform,
                    color = platformColor,
                    modifier = Modifier.padding(
                        horizontal = 14.dp,
                        vertical = 7.dp
                    ),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold
                )
            }

                Spacer(modifier = Modifier.height(24.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = AuraColors.Surface
                    ),
                    border = BorderStroke(
                        1.dp,
                        AuraColors.Border
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {

                        Text(
                            text = "INFORMATION",
                            color = AuraColors.Accent,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                        DetailRow(
                            label = "Genre",
                            value = game.genre
                        )

                        DetailRow(
                            label = "Developer",
                            value = game.developer
                        )

                        DetailRow(
                            label = "Release Year",
                            value = game.release_year.toString()
                        )

                        DetailRow(
                            label = "Rating",
                            value = game.rating.toString()
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "About This Game",
                    color = AuraColors.Accent,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = AuraColors.Surface
                    ),
                    border = BorderStroke(
                        1.dp,
                        AuraColors.Border
                    )
                ) {

                    Text(
                        text = game.description,
                        modifier = Modifier.padding(18.dp),
                        color = AuraColors.Muted,
                        style = MaterialTheme.typography.bodyLarge,
                        lineHeight = 26.sp
                    )
                }

                Spacer(modifier = Modifier.height(30.dp))
            }
        }
    }

    @Composable
    fun DetailRow(
        label: String,
        value: String
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = label,
                color = AuraColors.Muted,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = value,
                color = AuraColors.Text,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.End
            )
        }
    }




