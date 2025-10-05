package com.example.moviesapp.presentation.movie_list.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.min
import coil.compose.AsyncImage
import com.example.moviesapp.common.Constant
import com.example.moviesapp.domain.model.movie.Movie

@Composable
fun MovieCardComponent(movie: Movie) {
        Card(modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth()
                .clickable {}
        ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                        AsyncImage(
                                model = "${Constant.IMAGE_BASE_URL}/w300/${movie.posterPath}",
                                contentDescription = movie.title,
                                modifier = Modifier
                                        .fillMaxWidth(),
                                contentScale = ContentScale.FillWidth,
                        )
                        Box(
                                modifier = Modifier
                                        .padding(4.dp)
                                        .padding(horizontal = 8.dp)
                                        .height(48.dp)
                                        .fillMaxWidth(),
                                contentAlignment = Alignment.Center,

                        ) {
                                Text(
                                        text = movie.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        maxLines = 2,
                                        overflow = TextOverflow.Clip,
                                        textAlign = TextAlign.Center,
                                )
                        }
                }
        }
}