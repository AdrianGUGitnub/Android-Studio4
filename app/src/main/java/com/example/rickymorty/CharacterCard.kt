package com.example.rickymorty

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.rickymorty.model.CharacterStatus
import com.example.rickymorty.model.CharacterBO

@Composable
fun CharacterCard(
    characterBO: CharacterBO,
    onLocationClick: (String) -> Unit,
    onEpisodeClick: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = MaterialTheme.shapes.medium
    ) {
        Row(modifier = Modifier.height(IntrinsicSize.Min)) {
            CharacterImage(imageUrl = characterBO.imageUrl, name = characterBO.name)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = characterBO.name,
                    fontSize = 16.sp,
                    maxLines = MAXLINES,
                    fontWeight = FontWeight.Bold
                )
                StatusIndicator(status = characterBO.status, species = characterBO.species)
                LabeledInfo(
                    label = stringResource(id = R.string.last_known_location),
                    value = characterBO.lastKnownLocation,
                    onClick = { onLocationClick(characterBO.lastKnownLocation) }
                )
                LabeledInfo(
                    label = stringResource(id = R.string.first_seen_in),
                    value = characterBO.firstSeenIn,
                    onClick = { onEpisodeClick(characterBO.firstSeenIn) }
                )
            }
        }
    }
}
@Composable
fun CharacterImage(imageUrl: String, name: String) {
    AsyncImage(
        model = imageUrl,
        contentDescription = name,
        modifier = Modifier
            .size(150.dp)
            .clip(MaterialTheme.shapes.medium),
        contentScale = ContentScale.Crop
    )
}
@Composable
fun StatusIndicator(status: CharacterStatus, species: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        val color = when (status) {
            CharacterStatus.Alive -> colorResource(id = R.color.status_alive)
            CharacterStatus.Dead -> colorResource(id = R.color.status_dead)
            CharacterStatus.Unknown -> colorResource(id = R.color.status_unknown)
        }
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(color)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "$status - $species",
            maxLines = MAXLINES,
            fontSize = 12.sp)
    }
}
@Composable
fun LabeledInfo(label: String, value: String, onClick: () -> Unit) {
    Column(modifier = Modifier.padding(top = 8.dp)) {
        Text(
            text = label,
            color = colorResource(id = R.color.text_secondary),
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = value,
            fontSize = 12.sp,
            maxLines = MAXLINES,
            modifier = Modifier.clickable { onClick() }
        )
    }
}