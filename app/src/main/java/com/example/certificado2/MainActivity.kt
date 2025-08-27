package com.example.certificado2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imeNestedScroll
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.certificado2.ui.theme.Certificado2Theme
import androidx.compose.foundation.layout.size

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Certificado2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        names = "Ramirez Navarrete Isaac",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(names: String, modifier: Modifier = Modifier) {
    val name = "Ramírez Navarrete Isaac"
    val Course = "Robotica"
    val number = 2

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.Center
        ) {
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Image(
                painter = painterResource(id = R.drawable.escudo_fi_color),
                contentDescription = null,
                modifier = Modifier.size(50.dp,50.dp), // mismo tamaño
                alpha = 1F
            )
            Text(
                text="Isaac Inc.",
                fontSize = 20.sp,
                textAlign = TextAlign.Center
            )
            Image(
                painter = painterResource(id = R.drawable.cropped_logo_unam_dorado_square),
                contentDescription = null,
                modifier = Modifier.size(50.dp,50.dp), // mismo tamaño
                alpha = 1F
            )
        }
        Text(
            text = "This certificate is presented to:",
            fontSize = 16.sp,
            modifier = modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Box(
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter =
                    painterResource(
                        id = R.drawable.android_certificate
                    ),
                contentDescription = null,
                modifier=modifier.fillMaxWidth(),
                alpha = 0.2F
            )
            Text(
                text = name,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = modifier.height(10.dp))
        Text(
            text = "has successfully completed $number hours course on:"
        )
        Text(
            text= Course,
            fontSize = 18.sp,
            modifier = modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Row(
            modifier= Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ){
            Column (horizontalAlignment = Alignment.CenterHorizontally){
                Image(
                    painter = painterResource(id=R.drawable.firma1),
                    contentDescription = null,
                    modifier = Modifier.size(80.dp,40.dp)
                )
                Text(text = "Dr. Juan Perez")
            }
            Column (horizontalAlignment = Alignment.CenterHorizontally){
                Image(
                    painter = painterResource(id=R.drawable.firma2),
                    contentDescription = null,
                    modifier = Modifier.size(80.dp,40.dp)
                )
                Text(text = "Dr. Juan Gomez")
            }
        }











    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Certificado2Theme {
        Greeting("Isaac Ramírez Navarrete")
    }
}