package com.stayview

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.stayview.core.SampleRooms
import com.stayview.rooms.RoomListScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // The lab adds the FF_ intent-extra override here, before setContent (Section 11).
        setContent {
            MaterialTheme {
                Surface { RoomListScreen(rooms = SampleRooms.all, onRoomClick = {}) }
            }
        }
    }
}
