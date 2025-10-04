package mg.a.courdjetoack.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import mg.a.courdjetoack.data.dao.AlarmDao
import mg.a.courdjetoack.data.entities.Alarm
import mg.a.courdjetoack.utils.Converters

@Database(entities = [Alarm::class], version = 1)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun alarmDao(): AlarmDao
}
