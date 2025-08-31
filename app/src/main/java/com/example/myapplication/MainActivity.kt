package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface (modifier = Modifier.fillMaxSize()) {
                    Cartevisite()

                }
            }
        }
    }
}

@Composable
fun Cartevisite(modifier: Modifier = Modifier) {


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF191914), // noir chaud
                        Color(0xFFC51F21)  // rouge logo
                    ),
                    start = Offset.Zero,
                    end = Offset.Infinite
                )
            )

    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CartevisiteImage()
            CartevisiteText(stringResource(R.string.name), stringResource(R.string.titre))
        }
        Column (
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CartevisiteIcon(stringResource(R.string.numero),
                stringResource(R.string.Mail), stringResource(R.string.loca)
            )
        }
    }


}
@Composable
fun CartevisiteText( name: String, titre: String,modifier: Modifier =Modifier){
    Text(
        textAlign = TextAlign.Center,
        text=name,
        color = Color.White,
        modifier=modifier
    )
    Text(
        text = titre,
        color = Color.White,
        modifier = modifier,
        fontWeight = FontWeight.Bold
    )
}
@Composable
fun CartevisiteImage(modifier: Modifier = Modifier){
        val image = painterResource(R.drawable.logo_eps)

        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.Crop ,
            modifier = Modifier.size(150.dp)
        )

}
@Composable
fun CartevisiteIcon(num: String, email: String, loc: String, modifier: Modifier = Modifier){
    Column {
        Row {

            Icon(
                imageVector = Icons.Filled.Phone,
                contentDescription = "Téléphone",
                tint = Color.Black,
                modifier = Modifier.padding(end=16.dp)
            )
            Text(
                text = num,
                color = Color.White,
                textAlign = TextAlign.Center
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        Row {
            Icon(
                imageVector = Icons.Filled.Email,
                contentDescription = "Email",
                tint = Color.Black,
                modifier = Modifier.padding(end=16.dp)
            )
            Text(
                text = email,
                color = Color.White,
            )
        }
        Row {
            Icon(
                imageVector = Icons.Filled.LocationOn,
                contentDescription = "Localisation",
                tint = Color.Black,
                modifier = Modifier.padding(end=16.dp)
            )
            Text(
                text = loc,
                color = Color.White,
            )
        }
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Cartevisite()
    }
}