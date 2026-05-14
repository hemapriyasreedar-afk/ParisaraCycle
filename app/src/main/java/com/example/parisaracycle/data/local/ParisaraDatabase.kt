package com.example.parisaracycle.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.parisaracycle.data.local.dao.DangerReportDao
import com.example.parisaracycle.data.local.entities.DangerReportEntity

@Database(entities = [DangerReportEntity::class], version = 1, exportSchema = false)
abstract class ParisaraDatabase : RoomDatabase() {
    abstract fun dangerReportDao(): DangerReportDao
}
