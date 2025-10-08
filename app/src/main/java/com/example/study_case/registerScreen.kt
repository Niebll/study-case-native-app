package com.example.study_case

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RegisterScreen() {
    var nama by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var nim by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Register") }) } // AppBar
    ) { padding ->
        // Layout pakai Column (kayak Column di Flutter)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center // isi di tengah vertikal
        ) {
            if (nama != "" && nim != "") {
                Text(text = result)
            }
            // Input Name
            OutlinedTextField(
                value = nama,                   // isi text
                onValueChange = { nama = it },  // update state saat diketik
                label = { Text("Name") },       // placeholder label
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp)) // jarak antar input
            OutlinedTextField(value = email, onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
                )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = nim, onValueChange = { nim = it },
                label = { Text("NIM") },
                modifier = Modifier.fillMaxWidth()
                )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = alamat, onValueChange = { alamat = it },
                label = { Text("Address") },
                modifier = Modifier.fillMaxWidth()
                )
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {
                             result = "hello, $nama - $nim"
            },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Daftar")
            }


        }
    }

}