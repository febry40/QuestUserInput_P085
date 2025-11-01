package com.example.formpendaftaran

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


val PageBackground = Color(0xFFF0F0F0)
val FormBackground = Color.White
val HeaderBackground = Color(0xFFBBDEFB)
val ButtonColor = Color(0xFF2196F3)
val LabelColor = Color(0xFF49454F)


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrationFormScreen() {
    var nama by rememberSaveable { mutableStateOf("") }
    var alamat by rememberSaveable { mutableStateOf("") }

    val jenisKelaminOptions = listOf("Laki-laki", "Perempuan")
    var selectedJenisKelamin by rememberSaveable { mutableStateOf("") }

    val statusOptions = listOf("Janda", "Lajang", "Duda")
    var selectedStatus by rememberSaveable { mutableStateOf("") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = PageBackground
    ) {
        Card(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 24.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = FormBackground),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                // HEADER
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            HeaderBackground,
                            shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
                        )
                        .padding(20.dp)
                ) {
                    Text(
                        text = "Formulir Pendaftaran",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }

                // ISI FORM
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    // --- NAMA LENGKAP ---
                    FormLabel(text = "NAMA LENGKAP")
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = nama,
                        onValueChange = { nama = it },
                        placeholder = { Text("Isian nama lengkap") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    // --- JENIS KELAMIN ---
                    FormLabel(text = "JENIS KELAMIN")
                    RadioButtonGroup(
                        options = jenisKelaminOptions,
                        selectedOption = selectedJenisKelamin,
                        onOptionSelected = { selectedJenisKelamin = it }
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    // --- STATUS PERKAWINAN ---
                    FormLabel(text = "STATUS PERKAWINAN")
                    RadioButtonGroup(
                        options = statusOptions,
                        selectedOption = selectedStatus,
                        onOptionSelected = { selectedStatus = it }
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    // --- ALAMAT ---
                    FormLabel(text = "ALAMAT")
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = alamat,
                        onValueChange = { alamat = it },
                        placeholder = { Text("Alamat") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(32.dp))

                    // --- TOMBOL SUBMIT ---
                    Button(
                        onClick = {
                            // Tambahkan aksi submit di sini
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = ButtonColor)
                    ) {
                        Text("Submit", fontSize = 16.sp, color = Color.White)
                    }
                }
            }
        }
    }
}

// --- Label Helper ---
@Composable
fun FormLabel(text: String) {
    Text(
        text = text,
        color = LabelColor,
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold
    )
}

// --- Radio Button Helper ---
@Composable
fun RadioButtonGroup(
    options: List<String>,
    selectedOption: String,
    onOptionSelected: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        options.forEach { option ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(
                        selected = (option == selectedOption),
                        onClick = { onOptionSelected(option) }
                    )
                    .padding(vertical = 4.dp)
            ) {
                RadioButton(
                    selected = (option == selectedOption),
                    onClick = { onOptionSelected(option) }
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = option, color = LabelColor)
            }
        }
    }
}

// --- Preview ---
@Preview(showBackground = true)
@Composable
fun RegistrationFormPreview() {
    RegistrationFormScreen()
}
