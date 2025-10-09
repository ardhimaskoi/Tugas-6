package com.filkom.mycv2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun Detail(onDaftar: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "HALAMAN DETAIL",
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth(),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleLarge
        )

        Text("NIM: 225150207111001", modifier = Modifier.padding(vertical = 6.dp))
        Text("Nama: Ardhimas Izzan", modifier = Modifier.padding(vertical = 6.dp))
        Text("Email: ardhimas@ub.ac.id", modifier = Modifier.padding(vertical = 6.dp))
        Text("Alamat: Malang", modifier = Modifier.padding(vertical = 6.dp))

        Button(
            modifier = Modifier.padding(top = 16.dp),
            onClick = onDaftar
        ) {
            Text("DAFTAR")
        }
    }
}
