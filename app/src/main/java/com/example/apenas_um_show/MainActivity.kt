package com.example.apenas_um_show

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.apenas_um_show.ui.theme.Apenas_um_showTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Apenas_um_showTheme {
               sorteio()
            }
        }
    }
}



@Composable
fun sorteio(){
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.yljddhm88rbm5pu5edekigewp3h),
            contentDescription = "Foto de fundo",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop


        )
    }

    var resultado by remember { mutableStateOf(1) }

    var personagens_show = when(resultado){
        1 -> R.drawable._63_8633798_rigby_2018_personagem_apenas_um_show_removebg_preview
        2 -> R.drawable._26_7262082_regular_show_benson_hd_png_download_removebg_preview
        3 -> R.drawable.oip_removebg_preview
        4 -> R.drawable.imgbin_mordecai_rigby_drawing_poster_others_00cpxncgwfrmtav5mbwnjxtjv_removebg_preview
        5 -> R.drawable.oip__1__removebg_preview
        6 -> R.drawable.oip__2__removebg_preview
        else -> R.drawable.oip__3__removebg_preview
    }

    Column (
        modifier = Modifier
            .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally


    ){ Image(
        painter = painterResource(personagens_show),
        contentDescription = "Personagens",
        modifier = Modifier
            .size(250.dp)
    )
        Button(onClick ={
            resultado = (1..7).random()


        } ) { Text("Descubra")}
    }



}
