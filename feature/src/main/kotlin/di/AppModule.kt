package di

import androidx.room.Room
import com.core.database.AppDatabase
import com.core.network.RetrofitClient
import com.data.CoursesRepository
import com.domain.GetCoursesUseCase
import com.feature.favorites.FavoritesViewModel
import com.feature.home.HomeViewModel
import com.feature.login.LoginViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { RetrofitClient.api }
    single { Room.databaseBuilder(androidContext(), AppDatabase::class.java, "db").build() }
    single { get<AppDatabase>().favoriteDao() }
    single { CoursesRepository(get(), get()) }
    single { GetCoursesUseCase(get()) }
    viewModel { HomeViewModel(get()) }
    viewModel { FavoritesViewModel(get()) }
    viewModel { LoginViewModel() }
}