package com.gratchet.assignment7.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    //***********************
    // Describe the lifecycle of the MainViewModel in relation to MainActivity. Why is it important
    // for the ViewModel to outlive configuration changes, and how does viewModel() assist with this?
    //***********************
    // How does the design of this application (with MainActivity, MainViewModel, and various
    // @Composable functions) exemplify the principle of separation of concerns? What are the
    // benefits of this approach?
    //***********************
    // How does the MainViewModel effectively manage the various pieces of data (e.g., student list,
    // loading status, input fields) that need to be observed and updated by the UI?
    //***********************
    var students by mutableStateOf<List<Student>>(emptyList())
        private set // 'private set' means the 'students' list can be read externally but only modified within this ViewModel.

    var isLoading by mutableStateOf(false)
        private set

    var newStudentName by mutableStateOf("")
        private set

    var newStudentGrade by mutableStateOf("")
        private set

    fun addStudent(name: String, grade: String) {
        val floatGrade = grade.toFloatOrNull()
        if (floatGrade != null) {
            students += Student(name, floatGrade)
            newStudentName = ""
            newStudentGrade = ""
        }
    }

    fun removeStudent(student: Student) {
        if (student in students) {
            students -= student
        }
    }

    fun calculateGPA(): Float {
        if (students.isEmpty()) {
            return 0f
        } else {
            var sum = 0f
            students.forEach { student ->
                sum += student.grade
            }
            return sum / students.size
        }
    }

    fun loadSampleData() {
        viewModelScope.launch {
            isLoading = true
            delay(1500)
            students = listOf(
                Student("Alice Johnson", 95f),
                Student("Bob Smith", 87f),
                Student("Carol Davis", 92f)
            )
            isLoading = false
        }
    }

    fun updateNewStudentName(name: String) {
        newStudentName = name
    }

    fun updateNewStudentGrade(grade: String) {
        newStudentGrade = grade
    }
}

data class Student(
    val name: String,
    val grade: Float
)