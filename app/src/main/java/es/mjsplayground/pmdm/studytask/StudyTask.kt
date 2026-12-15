package es.mjsplayground.pmdm.studytask


data class StudyTask(val id: Long, val title: String, val subject: String, val done: Boolean = false)

fun SampleTask(): List<StudyTask> = listOf(
    StudyTask(1, "Task 1", "DEIN"),
    StudyTask(2, "Task 2", "ACDA", true)
)