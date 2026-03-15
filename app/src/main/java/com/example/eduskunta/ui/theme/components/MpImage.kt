package com.example.eduskunta.ui.theme.components

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.eduskunta.R
import com.example.eduskunta.data.db.MpEntity

@Composable
fun MpImage(mp: MpEntity) {
    val url = "https://users.metropolia.fi/~peterh/edustajakuvat/${mp.lastname}-${mp.firstname}-web-${mp.personNumber}.jpg"

    AsyncImage(
        model = url,
        contentDescription = null,
        modifier = Modifier.size(120.dp),
        //error = painterResource(R.drawable.placeholder)
    )
}
