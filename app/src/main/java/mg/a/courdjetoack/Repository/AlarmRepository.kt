package mg.a.courdjetoack.Repository

import mg.a.courdjetoack.data.dao.AlarmDao
import mg.a.courdjetoack.data.entities.Alarm
import javax.inject.Inject
import javax.inject.Singleton


interface AlarmRepository {
    suspend fun getEnabledAlarms(): List<Alarm>
    suspend fun getAlarms(): List<Alarm>
    suspend fun getAlarmById(id: String): Alarm?
    suspend fun updateAlarm(alarm: Alarm)
    suspend fun insertAlarm(alarm: Alarm)
}

@Singleton
class AlarmRepositoryImpl @Inject constructor(private val alarmDao: AlarmDao) : AlarmRepository {
    override suspend fun getEnabledAlarms(): List<Alarm> {
        return alarmDao.getEnabledAlarms()
    }

    override suspend fun getAlarms(): List<Alarm> {
        return alarmDao.getAlarms()
    }

    override suspend fun getAlarmById(id: String): Alarm? {
        return alarmDao.getAlarmById(id)
    }

    override suspend fun updateAlarm(alarm: Alarm) {
        alarmDao.updateAlarm(alarm)
    }

    override suspend fun insertAlarm(alarm: Alarm) {
        alarmDao.insertAlarm(alarm)
    }
}
