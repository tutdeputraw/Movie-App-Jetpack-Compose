package com.example.moviesapp.data.remote

import com.example.moviesapp.common.Pagination
import com.example.moviesapp.data.remote.dto.MovieDto
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieApi {
    @GET("movie/popular")
    suspend fun getPopularMovies(@Query("page") page: Int): Pagination<MovieDto>
}