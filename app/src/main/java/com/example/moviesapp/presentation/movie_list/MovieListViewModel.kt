package com.example.moviesapp.presentation.movie_list

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.moviesapp.common.Pagination
import com.example.moviesapp.common.Resource
import com.example.moviesapp.domain.model.movie.Movie
import com.example.moviesapp.domain.usecase.movie.GetMoviesUseCase
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MovieListViewModel @Inject constructor(
    private val getMoviesUseCase: GetMoviesUseCase
): ViewModel() {
    private val _state = mutableStateOf(MovieListState())
    val state: State<MovieListState> = _state

    init {
        getMovies()
    }

    private fun getMovies() {
        getMoviesUseCase().onEach { result ->
            when (result) {
                is Resource.Success<Pagination<Movie>> -> {
                    _state.value = MovieListState(
                        movies = result.data ?: Pagination(page = 0, results = emptyList(),total_pages = 0, total_results = 0)
                    )
                }

                is Resource.Error<Pagination<Movie>> -> {
                    _state.value = MovieListState(error = result.message ?: "An unexpected error occured")
                }

                is Resource.Loading<Pagination<Movie>> -> {
                    _state.value = MovieListState(isLoading = true)
                }
            }
        }.launchIn(viewModelScope)
    }
}