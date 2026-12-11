package com.stayview.rooms

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.stayview.core.Analytics
import com.stayview.core.Room

@Composable
fun RoomListScreen(rooms: List<Room>, onRoomClick: (Room) -> Unit) {
    var filter by remember { mutableStateOf(RoomFilter()) }
    val filteredRooms = rooms.filter(filter::matches)

    LaunchedEffect(Unit) { Analytics.trackScreenView("room_listing") }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Text(
                "Our Rooms & Suites",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.testTag("roomListHeading"),
            )
        }
        item { FilterBar(filter = filter, onChange = { filter = it }) }
        items(filteredRooms, key = { it.id }) { room ->
            RoomCard(room = room, onClick = onRoomClick)
        }
    }
}
