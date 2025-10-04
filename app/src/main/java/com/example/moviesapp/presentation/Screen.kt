package com.example.moviesapp.presentation

sealed class Screen(val path: String) {
    object MovieList: Screen("movie_list_screen")
    object MovieDetail: Screen("movie_detail_screen")
}