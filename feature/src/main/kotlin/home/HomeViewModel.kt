package home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.network.CourseDto
import com.domain.GetCoursesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getCoursesUseCase: GetCoursesUseCase
) : ViewModel() {

    private val _courses = MutableStateFlow<List<CourseDto>>(emptyList())
    val courses: StateFlow<List<CourseDto>> = _courses

    init {
        fetchCourses()
    }

    fun fetchCourses() {
        viewModelScope.launch {
            val list = getCoursesUseCase()
            _courses.value = list.sortedByDescending { it.publishDate }
        }
    }

    fun addToFavorites(course: CourseDto) {
    }
}