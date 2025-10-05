package com.example.moviesapp.domain.usecase.movie

import com.example.moviesapp.common.Pagination
import com.example.moviesapp.common.Resource
import com.example.moviesapp.data.remote.dto.toMovie
import com.example.moviesapp.domain.model.movie.Movie
import com.example.moviesapp.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okio.IOException
import retrofit2.HttpException
import javax.inject.Inject

class GetMoviesUseCase @Inject constructor(
    private val movieRepository: MovieRepository,
) {
     operator fun invoke(page: Int): Flow<Resource<Pagination<Movie>>> = flow {
         try {
             emit(Resource.Loading())
             val movies = movieRepository.getMovies(page)
             val parsedMovies: Pagination<Movie> = Pagination(
                 page = movies.page,
                 results = movies.results.map { it.toMovie() },
                 total_pages = movies.total_pages,
                 total_results = movies.total_results
             )
             emit(Resource.Success(parsedMovies))
         } catch (e: HttpException) {
             emit(Resource.Error(e.localizedMessage ?: "An unexpected error occured"))
         } catch (e: IOException) {
             emit( Resource.Error("Couldn't reach server. Check your internet connection."))
         }
     }
}