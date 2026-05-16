package com.example.nammarastehealth.ui.roads

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Road(
    val name: String,
    val status: String
)

@Composable
fun RoadsScreen() {

    val roads = listOf(
        Road("Dharwad Main Road", "GOOD"),
        Road("Belagavi Link Road", "POOR"),
        Road("Gadag Rural Road", "FAIR"),
        Road("Mysuru Highway", "CRITICAL")
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        item {

            Text(
                text = "Road Directory",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))
        }

        items(roads) { road ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = road.name,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Status: ${road.status}",
                        color = when (road.status) {
                            "GOOD" -> androidx.compose.ui.graphics.Color.Green
                            "FAIR" -> androidx.compose.ui.graphics.Color(0xFFFFA500)
                            "POOR" -> androidx.compose.ui.graphics.Color.Red
                            else -> androidx.compose.ui.graphics.Color.Gray
                        }
                    )
                }
            }
        }
    }
}
