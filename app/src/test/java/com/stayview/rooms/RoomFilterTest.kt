package com.stayview.rooms

import com.stayview.core.SampleRooms
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RoomFilterTest {
    @Test fun all_matchesEveryRoom() =
        assertEquals(SampleRooms.all.size, SampleRooms.all.filter(RoomFilter()::matches).size)

    @Test fun guests_filtersCapacity() =
        assertTrue(SampleRooms.all.filter(RoomFilter(minGuests = 4)::matches).all { it.maxGuests >= 4 })
}
