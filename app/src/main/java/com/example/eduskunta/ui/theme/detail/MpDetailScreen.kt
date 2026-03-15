package com.example.eduskunta.ui.theme.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.eduskunta.data.db.MpEntity
import com.example.eduskunta.data.db.RatingEntity

@Composable
fun MpDetailScreen(
    mp: MpEntity,
    ratings: List<RatingEntity>,
    onAddRating: (Boolean, String) -> Unit
) {
    Column(Modifier.padding(16.dp)) {

        Text(mp.firstname + " " + mp.lastname, style = MaterialTheme.typography.headlineMedium)
        Text("Partido: ${mp.party}")
        Text("Vaalipiiri: ${mp.constituency}")
        Text("Año de nacimiento: ${mp.bornYear}")

        Spacer(Modifier.height(16.dp))

        Text("Valoraciones:", style = MaterialTheme.typography.titleMedium)

        ratings.forEach {
            Text("${if (it.isPositive) "+" else "-"} ${it.comment}")
        }

        Spacer(Modifier.height(16.dp))

        var comment by remember { mutableStateOf("") }

        OutlinedTextField(
            value = comment,
            onValueChange = { comment = it },
            label = { Text("Comentario") }
        )

        Row {
             Button(onClick = { onAddRating(true, comment) }) { Text("👍 Positivo") }
            Spacer(Modifier.width(8.dp))
            Button(onClick = { onAddRating(false, comment) }) { Text("👎 Negativo") }
        }
    }
}
