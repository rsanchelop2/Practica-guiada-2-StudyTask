package es.mjsplayground.pmdm.studytask

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "tasks")
data class StudyTask(
    @PrimaryKey(autoGenerate = true)
    val id: Long= 0L,
    val title: String,
    val subject: String,
    val done: Boolean = false

)
fun SampleTask(): List<StudyTask> = listOf(
    StudyTask(1, "Task 1", "DEIN"),
    StudyTask(2, "Task 2", "ACDA", true)
)