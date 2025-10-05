package com.example.moviesapp.data.repository

import com.example.moviesapp.common.Pagination
import com.example.moviesapp.data.remote.MovieApi
import com.example.moviesapp.data.remote.dto.MovieDto
import com.example.moviesapp.domain.repository.MovieRepository
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val movieApi: MovieApi
): MovieRepository {
    override suspend fun getMovies(page: Int): Pagination<MovieDto> {
        return movieApi.getPopularMovies(page)
    }
}