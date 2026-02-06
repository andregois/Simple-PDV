package com.aygo.mypdvcielo.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.aygo.mypdvcielo.navigation.AppNavHost
import com.aygo.mypdvcielo.presentation.feature.checkout.CheckoutScreen
import com.aygo.mypdvcielo.presentation.feature.productlist.ProductListScreen
import com.aygo.mypdvcielo.ui.theme.MyPDVCieloTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyPDVCieloTheme {
                AppNavHost()
            }
        }
    }
}
