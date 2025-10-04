package com.example.moviesapp.data.remote

import com.example.moviesapp.common.Pagination
import com.example.moviesapp.data.remote.dto.MovieDto
import retrofit2.http.GET

interface MovieApi {
    @GET("movie/popular")
    suspend fun getPopularMovies(): Pagination<MovieDto>
}