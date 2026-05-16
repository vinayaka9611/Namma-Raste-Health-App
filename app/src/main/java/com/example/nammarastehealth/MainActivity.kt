package com.example.nammarastehealth

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.nammarastehealth.ui.login.LoginScreen
import com.example.nammarastehealth.ui.reports.ReportsScreen
import com.example.nammarastehealth.ui.theme.NammaRasteHealthTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            NammaRasteHealthTheme {

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) {

                    var isLoggedIn by remember {
                        mutableStateOf(false)
                    }

                    if (isLoggedIn) {

                        ReportsScreen()

                    } else {

                        LoginScreen(
                            onLoginSuccess = {
                                isLoggedIn = true
                            }
                        )
                    }
                }
            }
        }
    }
}