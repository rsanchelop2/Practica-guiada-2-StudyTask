package es.mjsplayground.pmdm.studytask.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import es.mjsplayground.pmdm.studytask.StudyTask
import es.mjsplayground.pmdm.studytask.dao.TaskDao

@Database(entities = [StudyTask::class], version = 1, exportSchema = false)
abstract class StudyTaskDatabase : RoomDatabase() {

    abstract fun taskDao(): TaskDao
    companion object {
        @Volatile
        private var INSTANCE: StudyTaskDatabase? = null

        fun getDatabase(context: Context): StudyTaskDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    StudyTaskDatabase::class.java,
                    "studyTask.db"
                ).build().also { INSTANCE = it }
            }
    }
}