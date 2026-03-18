package network

import retrofit2.http.GET

data class CourseDto(
    val id: Int,
    val title: String,
    val text: String,
    val price: String,
    val rate: String,
    val startDate: String,
    var hasLike: Boolean,
    val publishDate: String
)

data class CoursesResponse(val courses: List<CourseDto>)

interface CoursesApi {
    @GET("courses")
    suspend fun getCourses(): CoursesResponse
}