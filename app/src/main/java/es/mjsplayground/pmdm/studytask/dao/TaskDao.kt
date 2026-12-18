package es.mjsplayground.pmdm.studytask.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import es.mjsplayground.pmdm.studytask.StudyTask
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks ORDER BY ID ASC")
    fun observeAll(): Flow<List<StudyTask>>

    @Insert
    suspend fun insert(task: StudyTask): Long

    @Query("UPDATE tasks SET done = NOT done WHERE id = :id")
    suspend fun toogle(id: Long)

    @Query("DELETE FROM tasks WHERE ID = :id ")
    suspend fun deleteById(id: Long)
}