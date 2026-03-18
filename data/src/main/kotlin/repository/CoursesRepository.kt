package repository

class CoursesRepository(
    private val api: CoursesApi,
    private val dao: FavoriteDao
) {
    suspend fun getCourses(): List<CourseDto> {
        val response = api.getCourses()
        val favorites = dao.getAll().map { it.id }
        return response.courses.map {
            it.copy(hasLike = favorites.contains(it.id))
        }
    }

    suspend fun addToFavorites(course: CourseDto) {
        dao.insert(
            FavoriteEntity(
                id = course.id,
                title = course.title,
                text = course.text,
                price = course.price,
                rate = course.rate,
                startDate = course.startDate,
                publishDate = course.publishDate
            )
        )
    }

    suspend fun removeFromFavorites(course: CourseDto) {
        dao.delete(FavoriteEntity(id = course.id, title = course.title, text = course.text, price = course.price, rate = course.rate, startDate = course.startDate, publishDate = course.publishDate))
    }

    suspend fun getFavorites(): List<FavoriteEntity> {
        return dao.getAll()
    }
}