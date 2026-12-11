package com.stayview.rooms

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.stayview.core.Analytics
import com.stayview.core.Room

/** V1 card. Stable — do not replace in place. */
@Composable
fun RoomCard(room: Room, onClick: (Room) -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("roomCard_${room.id}")
            .clickable {
                Analytics.trackTap(
                    screen = "room_listing",
                    element = "room_card",
                    properties = mapOf("room_id" to room.id, "price" to room.pricePerNight),
                )
                onClick(room)
            },
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(room.name, style = MaterialTheme.typography.titleMedium)
            Text(room.shortDescription, style = MaterialTheme.typography.bodyMedium)
            Text("${room.currency} ${room.pricePerNight} / night", style = MaterialTheme.typography.labelLarge)
        }
    }
}
