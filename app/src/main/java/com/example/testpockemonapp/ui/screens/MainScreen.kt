package com.example.testpockemonapp.ui.screens

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.paging.Pager
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import coil.compose.AsyncImage
import com.example.testpockemonapp.R
import com.example.testpockemonapp.data.model.PokemonUI
import com.example.testpockemonapp.viewmodel.MainViewModel

@Composable
fun MainScreen(
    navController: NavController,
    mainViewModel: MainViewModel
) {
    val state by mainViewModel.state.collectAsStateWithLifecycle()

    MainScreenContent(
        pokemonsList = state.list,
        onAddToFav = { },
        onDelFromFav = { },
        deleteFromList = { }
    )
}

@Composable
fun MainScreenContent(
    pager: Pager<Int, PokemonUI>,
    onAddToFav: (Int) -> Unit,
    onDelFromFav: (Int) -> Unit,
    deleteFromList: (Int) -> Unit
) {
    val lazyPagingItems = pager.flow.collectAsLazyPagingItems()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
        contentPadding = PaddingValues(12.dp),
    ) {
        items(
            lazyPagingItems.itemCount,
            key = lazyPagingItems.itemKey { it.id }
        ) { index ->
            val pokemon = lazyPagingItems[index]
            if(pokemon != null) {
                PokemonItem(
                    pokemon = pokemon,
                    onAddToFav = onAddToFav,
                    onDelFromFav = onDelFromFav,
                    deleteFromList = deleteFromList
                )
            } else {
                // placeholder
            }
        }
    }
}

@Composable
fun PokemonItem(
    pokemon: PokemonUI,
    onAddToFav: (Int) -> Unit,
    onDelFromFav: (Int) -> Unit,
    deleteFromList: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color.Black.copy(alpha = 0.2f)),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            modifier = Modifier
                .weight(1f)
                .padding(4.dp),
            text = pokemon.name,
            style = TextStyle(
                fontSize = 18.sp,
            )
        )

        AsyncImage(
            modifier = Modifier
                .weight(1f)
                .padding(4.dp)
                .aspectRatio(1f)
                .size(50.dp),
            model = pokemon.pokemonImage.imgUrl,
            contentDescription = ""
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(4.dp),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = { deleteFromList(pokemon.id) }
            ) { Text("delete") }
            IconButton(
                onClick = {
                    if(pokemon.isFavourite) {
                        onDelFromFav(pokemon.id)
                    } else {
                        onAddToFav(pokemon.id)
                    }
                }
            ) {
                if(pokemon.isFavourite) {
                    Icon(
                        painter = painterResource(R.drawable.fav_icon_fill),
                        contentDescription = "",
                        )
                } else {
                    Icon(
                        painter = painterResource(R.drawable.fav_icon),
                        contentDescription = "",
                        )
                }
            }
        }
    }
}

