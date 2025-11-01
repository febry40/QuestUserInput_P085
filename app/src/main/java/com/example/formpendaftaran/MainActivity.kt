package com.example.formpendaftaran

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.formpendaftaran.ui.theme.FormPendaftaranTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FormPendaftaranTheme {
                RegistrationFormScreen()
            }
        }
    }
}
