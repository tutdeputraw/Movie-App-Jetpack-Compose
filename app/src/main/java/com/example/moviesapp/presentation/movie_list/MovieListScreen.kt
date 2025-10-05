package com.example.moviesapp.presentation.movie_list

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.moviesapp.presentation.movie_list.components.MovieCardComponent

@Composable
fun MovieListScreen(
    navController: NavController,
    viewModel: MovieListViewModel = hiltViewModel()
) {
    val state = viewModel.state.value
    PullToRefreshBox(
        onRefresh = { viewModel.pullToRefreshMovies() },
        isRefreshing = state.isLoadingPullToRefresh
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxSize().padding(padding)
            ) {
                items(state.movies.results.size) { index ->
                    val movie = state.movies.results[index]
                    MovieCardComponent(movie)

                    val isLastIndex = index == state.movies.results.size - 1
                    if (isLastIndex) {
                        viewModel.loadMoreMovies()
                    }
                }

                item(span = { GridItemSpan(maxLineSpan) }) {
                    if (state.movies.total_results > 0) {
                        LoadingIndicator()
                    }
                }
            }
        }
    }

    if (state.isLoading && state.movies.total_results == 0) {
        LoadingIndicator()
    }
}

@Composable
private fun LoadingIndicator() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}