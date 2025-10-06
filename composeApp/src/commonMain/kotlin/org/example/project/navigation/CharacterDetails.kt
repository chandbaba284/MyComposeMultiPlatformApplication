package org.example.project.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import coil3.compose.AsyncImage
import org.example.project.Characters
import org.example.project.expect.CharacterDetailStrings
import org.example.project.presentation.Characters.CharactersScreen
import org.example.project.presentation.viewmodel.CharacterDetailsViewModel
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.koinInject

class CharacterDetails(val id: String) : Screen {
    @Composable
    override fun Content() {
        val characterDetailsViewModel = koinInject<CharacterDetailsViewModel>()
        LaunchedEffect(Unit) {
            characterDetailsViewModel.getCharacterDetailsById(id.toLong())
        }
        val characterDetails by characterDetailsViewModel.characterDetails.collectAsState()
        Column(
            modifier = Modifier.fillMaxSize().systemBarsPadding()
        ) {
            if (characterDetails.isNotEmpty()) {
                CharacterDetailsScreen(characterDetails.first())
            }
        }
    }

}

@Composable
fun ColumnScope.CharacterDetailsScreen(character: Characters) {
    val strings = remember { CharacterDetailStrings() }
    Box(modifier = Modifier.fillMaxWidth().weight(1f).background(Color.White)) {
        AsyncImage(
            character.image,
            contentDescription = "",
            modifier = Modifier.fillMaxWidth()


        )
    }
    Box(modifier = Modifier.fillMaxWidth().weight(1f).background(Color.White)) {
        Column {
            Text(
                text = strings.name,
                style = TextStyle(fontSize = CharacterDetailsConstants.HEADING_SIZE)
            )
            Text(
                text = character.name.toString(),
                style = TextStyle(fontSize = CharacterDetailsConstants.TITLE_SIZE)
            )
        }
    }
}

object CharacterDetailsConstants {
    val HEADING_SIZE = 24.sp
    val TITLE_SIZE = 16.sp
}