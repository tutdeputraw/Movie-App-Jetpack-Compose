package com.example.moviesapp.data.remote.dto

import com.example.moviesapp.domain.model.movie.Movie

data class MovieDto(
    val adult: Boolean?,
    val backdrop_path: String?,
    val genre_ids: List<Int>?,
    val id: Int?,
    val original_language: String?,
    val original_title: String?,
    val overview: String?,
    val popularity: Double?,
    val poster_path: String?,
    val release_date: String?,
    val title: String?,
    val video: Boolean?,
    val vote_average: Double?,
    val vote_count: Int
)

fun MovieDto.toMovie(): Movie {
    return Movie(
        title = title ?: "",
        adult = adult,
        backdropPath = backdrop_path,
        genreIds = genre_ids,
        id = id,
        originalLanguage = original_language,
        originalTitle = original_title,
        overview = overview,
        popularity = popularity,
        posterPath = poster_path,
        releaseDate = release_date,
        video = video,
        voteAverage = vote_average,
        voteCount = vote_count,
    )
}