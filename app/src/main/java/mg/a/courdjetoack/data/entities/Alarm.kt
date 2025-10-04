package mg.a.courdjetoack.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID


@Entity(tableName = "alarms")
data class Alarm(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val time: String,
    val hour: Int,
    val minute: Int,
    val label: String = "Alarme",
    val isEnabled: Boolean = true,
    val days: List<String> = listOf("L", "M", "M", "J", "V", "S", "D"),
    val ringtone: String = "Default",
    val vibrate: Boolean = true,
    val snooze: Boolean = true
)