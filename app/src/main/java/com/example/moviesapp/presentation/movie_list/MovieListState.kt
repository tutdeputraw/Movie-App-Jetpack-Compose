package com.example.moviesapp.presentation.movie_list

import com.example.moviesapp.common.Pagination
import com.example.moviesapp.domain.model.movie.Movie

data class MovieListState(
    val isLoading: Boolean = false,
    val isLoadingPullToRefresh: Boolean = false,
    val error: String = "",
    val movies: Pagination<Movie> = Pagination(
        page = 0,
        results = emptyList(),
        total_pages = 0,
        total_results = 0
    )
)
