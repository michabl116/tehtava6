package com.example.eduskunta.ui.theme.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.eduskunta.data.db.MpEntity

@Composable
fun MpListScreen(mps: List<MpEntity>, onSelect: (Int) -> Unit) {
    val grouped = mps.groupBy { it.party }

    LazyColumn {
        grouped.forEach { (party, members) ->
            item {
                Text(
                    text = party,
                    style = MaterialTheme.typography.titleLarge
                )
            }
            items(members) { mp ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clickable { onSelect(mp.personNumber) }
                        .padding(8.dp)
                ) {
                    Text("${mp.firstname} ${mp.lastname}")
                }
            }
        }
    }
}
