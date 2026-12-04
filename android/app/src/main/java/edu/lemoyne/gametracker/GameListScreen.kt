package edu.lemoyne.gametracker

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import edu.lemoyne.gametracker.ui.theme.AuraColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale


@Composable
fun GameListScreen(
    games: List<Game>,
    isLoading: Boolean,
    errorMessage: String?,
    onGameClick: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(
                        Color(0xFF7A2323),
                        AuraColors.Background
                    ),
                    center = androidx.compose.ui.geometry.Offset(180f, 0f),
                    radius = 100f

                )
            )
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "YOUR LIBRARY",
            color = AuraColors.Muted,
            style = MaterialTheme.typography.labelSmall,
            letterSpacing = 2.sp
        )

        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Game Tracker",
            color = AuraColors.Text,
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Explore your game collection",
            color = AuraColors.Muted,
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = AuraColors.Accent)
            }
        } else if (errorMessage != null) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        } else if (games.isEmpty()) {
            Text(
                "No games found.",
                color = AuraColors.Muted
            )
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {


                items(games, key = { it.id }) { game ->

                    val platformColor = when {
                        game.platform.contains("Xbox", ignoreCase = true) ->
                            AuraColors.Xbox

                        game.platform.contains("Playstation", ignoreCase = true) ->
                            AuraColors.PlayStation

                        game.platform.contains("Nintendo", ignoreCase = true) ->
                            AuraColors.Nintendo

                        game.platform.contains("PC", ignoreCase = true) ->
                            AuraColors.PC

                        else -> AuraColors.Accent
                    }
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .clickable {
                                onGameClick(game.id)
                            },
                        shape = RoundedCornerShape(12.dp),

                        colors = CardDefaults.cardColors(
                            containerColor = AuraColors.Surface

                        ),


                        border = BorderStroke(
                            1.dp,
                            AuraColors.Border
                        )
                    ) {
                        val imageUrl = game.img_url


                        Column {

                            if (!imageUrl.isNullOrBlank()) {

                                AsyncImage(
                                    model = imageUrl,
                                    contentDescription = "${game.title} cover",
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(170.dp)
                                        .clip(
                                            RoundedCornerShape(
                                                topStart = 12.dp,
                                                topEnd = 12.dp
                                            )
                                        ),
                                    contentScale = ContentScale.Crop
                                )
                            }

                            Row(
                            modifier = Modifier.height(IntrinsicSize.Min)
                        ) {

                            Box(
                                modifier = Modifier
                                    .width(7.dp)
                                    .fillMaxHeight()
                                    .background(platformColor)
                            )


                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(16.dp)
                            ) {
                                Text(
                                    text = game.title,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = AuraColors.Text,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(10.dp))


                                Surface(
                                    color = platformColor.copy(alpha = 0.15f),
                                    shape = CircleShape
                                ) {
                                    Text(
                                        text = game.platform,
                                        color = platformColor,
                                        modifier = Modifier.padding(
                                            horizontal = 12.dp,
                                            vertical = 5.dp
                                        ),
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                Spacer(modifier = Modifier.height(12.dp))


                                Text(
                                    text = "GENRE",
                                    color = AuraColors.Muted,
                                    style = MaterialTheme.typography.labelSmall,
                                    letterSpacing = 1.5.sp
                                )

                                Text(
                                    text = game.genre,
                                    color = AuraColors.Text,
                                    style = MaterialTheme.typography.bodyMedium
                                )

                                Spacer(modifier = Modifier.height(8.dp))


                                Text(
                                    text = "Rating: ${game.rating}",
                                    color = AuraColors.Accent,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}}