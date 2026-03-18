package usercase

import network.CourseDto


class GetCoursesUseCase(private val repository: CoursesRepository) {
    suspend operator fun invoke(): List<CourseDto> {
        return repository.getCourses()
    }
}