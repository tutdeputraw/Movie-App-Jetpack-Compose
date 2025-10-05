package com.example.moviesapp.domain.repository

import com.example.moviesapp.common.Pagination
import com.example.moviesapp.data.remote.dto.MovieDto

interface MovieRepository {
    suspend fun getMovies(page: Int): Pagination<MovieDto>
}