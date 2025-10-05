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
        getMovies(1, false)
    }

    fun getMovies(page: Int = 1, isRefresh: Boolean = false) {
        getMoviesUseCase(page).onEach { result ->
            when (result) {
                is Resource.Loading -> {
                    _state.value = state.value.copy(
                        isLoading = !isRefresh,
                        isLoadingPullToRefresh = isRefresh
                    )
                }

                is Resource.Success -> {
                    val newPagination = result.data!!
                    val newMovies = newPagination.results
                    val currentMovies = if (page == 1) emptyList() else state.value.movies.results

                    _state.value = state.value.copy(
                        isLoading = false,
                        isLoadingPullToRefresh = false,
                        error = "",
                        movies = newPagination.copy(
                            results = currentMovies + newMovies
                        )
                    )
                }

                is Resource.Error<Pagination<Movie>> -> {
                    _state.value = state.value.copy(
                        isLoading = false,
                        isLoadingPullToRefresh = false,
                        error = result.message ?: "An unexpected error occured"
                    )
                }
            }
        }.launchIn(viewModelScope)
    }

    fun loadMoreMovies() {
        val currentPage = state.value.movies.page
        val totalPages = state.value.movies.total_pages
        val currentSize = state.value.movies.results.size
        val totalSize = state.value.movies.total_results

        if (currentPage >= totalPages || currentSize >= totalSize) return

        getMovies(currentPage + 1)
    }

    fun pullToRefreshMovies() {
        getMovies(1, true)
    }
}