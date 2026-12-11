package com.stayview.rooms

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.stayview.core.Room

data class RoomFilter(val category: String = "all", val minGuests: Int = 1) {
    fun matches(room: Room): Boolean =
        (category == "all" || room.category == category) && room.maxGuests >= minGuests
}

@Composable
fun FilterBar(filter: RoomFilter, onChange: (RoomFilter) -> Unit) {
    val categories = listOf("all", "standard", "deluxe", "family", "suite")
    Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        modifier = Modifier.testTag("filterBar").horizontalScroll(rememberScrollState()),
    ) {
        categories.forEach { c ->
            FilterChip(
                selected = filter.category == c,
                onClick = { onChange(filter.copy(category = c)) },
                label = { Text(c.replaceFirstChar { it.uppercase() }) },
            )
        }
    }
}
