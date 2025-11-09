package com.example.apkanasecurity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.apkanasecurity.ui.theme.ApkaNaSecurityTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ApkaNaSecurityTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen(viewModel = viewModel())
                }
            }
        }
    }
}
@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    viewModel: CharacterViewModel = viewModel()
) {
    val characters by viewModel.characters.collectAsState()
    val idCharactersList by viewModel.idCharactersList.collectAsState()

    val fetchAllCharacters = {
        viewModel.fetchAllCharacters()
    }
    val fetchCharacterById = {
        viewModel.fetchCharacterById(1)
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 48.dp, start = 16.dp, end = 16.dp, bottom = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { fetchAllCharacters() }) {
                Text("Pobierz wszystkich")
            }
            Button(onClick = { fetchCharacterById() }) {
                Text("Pobierz postać ID: 1")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        if (idCharactersList.isNotEmpty()) {
            Column(modifier = Modifier.fillMaxWidth()) {
                idCharactersList.forEach { character ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("ID: ${character.id}")
                            Text("Nazwa: ${character.name}")
                            Text("Status: ${character.status}")
                            Text("Gatunek: ${character.species}")
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                }
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        LazyColumn(modifier = Modifier.fillMaxWidth()) {
            items(characters) { postac ->
                Text(
                    text = "${postac.id}: ${postac.name} (${postac.species})",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                )
                HorizontalDivider()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    ApkaNaSecurityTheme {
    }
}