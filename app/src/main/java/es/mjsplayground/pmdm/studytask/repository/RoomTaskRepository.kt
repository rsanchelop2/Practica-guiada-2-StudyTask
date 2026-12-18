package es.mjsplayground.pmdm.studytask.repository

import es.mjsplayground.pmdm.studytask.StudyTask
import es.mjsplayground.pmdm.studytask.dao.TaskDao
import kotlinx.coroutines.flow.Flow

class RoomTaskRepository(private val dao: TaskDao) {

    fun observeAll(): Flow<List<StudyTask>> = dao.observeAll()

    suspend fun add(title: String, subject: String) {
        dao.insert(StudyTask(title = title, subject = subject))
    }

    suspend fun toggle(id: Long) {
        dao.toogle(id = id)
    }

    suspend fun delete(id: Long) {
        dao.deleteById(id = id)
    }
}