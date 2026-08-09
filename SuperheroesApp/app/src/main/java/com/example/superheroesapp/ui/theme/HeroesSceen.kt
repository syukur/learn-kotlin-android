package com.example.superheroesapp.ui.theme

import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.superheroesapp.model.Hero
import com.example.superheroesapp.model.HeroesRepository


@Composable
fun HeroItem(
    modifier: Modifier = Modifier,
    hero: Hero
){
    Card(
        modifier = modifier
    ) {

        Row(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = stringResource(hero.nameRes),
                    style = MaterialTheme.typography.displaySmall
                )
                Text(
                    text = stringResource(hero.descriptionRes),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Spacer(Modifier.width(16.dp))
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(8.dp))

            ){
                Image(
                    painter = painterResource(hero.imageRes),
                    contentDescription = null,
                    alignment = Alignment.Center,
                    contentScale = ContentScale.FillWidth
                )
            }

        }

    }
}

@Composable
fun HeroList(heroes: List<Hero>, modifier: Modifier = Modifier){

    LazyColumn{
        items(heroes.size){ index ->
            HeroItem(
                hero = heroes.get(index),
                modifier = Modifier.padding(
                    bottom = 8.dp,
                    start = 16.dp,
                    end = 16.dp
                )
            )
        }
    }
}

@Preview
@Composable
fun HeroListPreview(){
    SuperheroesTheme() {
        HeroList(heroes = HeroesRepository.heroes)
    }
}

@Preview
@Composable
fun HeroItemPreview(){

    val hero = HeroesRepository.heroes.get(2)

    SuperheroesTheme() {
        HeroItem(
            hero = hero
        )
    }
}