package com.gkh.onepiecestockmarket.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import onepiecestockmarket.composeapp.generated.resources.Res
import onepiecestockmarket.composeapp.generated.resources.login_background
import onepiecestockmarket.composeapp.generated.resources.one_piece_text_logo
import org.jetbrains.compose.resources.painterResource

@Composable
fun WelcomeScreen() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center, ) {
        Image(
            painter = painterResource(Res.drawable.login_background),
            contentDescription = null,

            )

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(Res.drawable.one_piece_text_logo),
                contentDescription = null,
            )
            Button(onClick = { /*TODO*/ }) {
                Text(text = "LOGIN")
            }
            Button(onClick = { /*TODO*/ }) {
                Text(text = "SING UP")
            }
        }
    }
}