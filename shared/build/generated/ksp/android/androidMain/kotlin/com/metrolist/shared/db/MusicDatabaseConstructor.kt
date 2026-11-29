package com.metrolist.shared.db

import androidx.room3.RoomDatabaseConstructor

public actual object MusicDatabaseConstructor : RoomDatabaseConstructor<MusicDatabase> {
  actual override fun initialize(): MusicDatabase = com.metrolist.shared.db.MusicDatabase_Impl()
}
