package com.elpato.calculadoracpmpert.CPM

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.elpato.calculadoracpmpert.Grafo.GrafoESEF
import com.elpato.calculadoracpmpert.Grafo.Actividad
import com.elpato.calculadoracpmpert.Grafo.AdyacenteESEF

var grafo = GrafoESEF()

var ListaActividades = mutableListOf<String>()
var ListaPredecesores = mutableListOf<String>()
var ListaDuracion = mutableListOf<String>()


var ListaEF = mutableListOf<Integer>()

fun TablaCPM(lPre: List<String>, lDur: List<String>) {
    for(i in 0 until lPre.size){
        ListaActividades.add(letraActividad(i))
    }
    ListaPredecesores = lPre.toMutableList()
    ListaDuracion = lDur.toMutableList()
    val filas = ListaActividades.size
    for (i in 0 until filas) {
        grafo.insertarActividad(ListaActividades[i],lDur[i])
    }
    for(i in 0 until filas){
        val listaPredecesores: List<String> = StrToList(lPre[i])
        for(elem in listaPredecesores){
            val index:Int = grafo.getPosicionPorLetra(elem)

            val antiOrigen:Actividad = grafo.getActividadPorPosicion(i)
            val actiDestino:Actividad = grafo.getActividadPorPosicion(index)
            grafo.insertarPredecesor(antiOrigen, actiDestino)
        }
    }

    ListaEF = grafo.EF() as MutableList<Integer>
}

fun StrToList(Str: String): List<String> {
    val Abecedario = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    val listaPredecesores: MutableList<String> = ArrayList()
    for(cad in Str){
        if(Abecedario.contains(cad.toString())) {
            listaPredecesores.add(cad.toString())
        }
    }
    return listaPredecesores
}



@Composable
fun CPMTablaDatos(navController: NavController){
    val listState = rememberLazyListState()

    Box(modifier=Modifier
        .fillMaxSize()
        .background(Color(0xFF00FFF6))
        .padding(10.dp,30.dp,10.dp,40.dp)
    ){
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Tabla\nCPM",
                lineHeight = 50.sp,
                textAlign = TextAlign.Center,
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold
            )
            LazyColumn(state = listState
            ) {
                items(ListaActividades.size) { index ->
                    LazyRow(){
                        item {
                            Spacer(Modifier.height(10.dp))
                            Row(Modifier.fillMaxWidth()) {
                                Box(
                                    modifier = Modifier
                                        .background(Color.Transparent)
                                        .width(30.dp)
                                        .height(30.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        "${index}.",
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .background(Color.White)
                                        .width(30.dp)
                                        .height(30.dp)
                                        .border(2.dp, Color.Black),
                                    contentAlignment = Alignment.Center
                                ) {
                                    val acti: Actividad = grafo.getActividadPorPosicion(index)
                                    Text(
                                        "${acti.getActividad()}.",
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .background(Color.White)
                                        .width(30.dp)
                                        .height(30.dp)
                                        .border(2.dp, Color.Black),
                                    contentAlignment = Alignment.Center
                                ) {
                                    val acti: Actividad = grafo.getActividadPorPosicion(index)
                                    Text(
                                        "${acti.getDuracion()}",
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Box(
                                    modifier = Modifier.width(15.dp).height(15.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("=", fontSize = 15.sp, fontWeight = FontWeight.Bold)
                                }

                                //---------------------------

                                val acti: Actividad = grafo.getActividadPorPosicion(index)
                                for (adyacente in grafo.getAdyacentesESEFDeLaActividad(acti)){
                                    Box(
                                        modifier = Modifier
                                            .background(Color.White)
                                            .width(40.dp)
                                            .height(30.dp)
                                            .border(2.dp, Color.Black),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        val acti: Actividad = grafo.getActividadPorPosicion(adyacente.indiceActividad)
                                        Text(
                                            "${acti.actividad}(${acti.getDuracion()})",
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Box(
                                        modifier = Modifier.width(15.dp).height(15.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text("->", fontSize = 15.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                }
                item { Spacer(Modifier.height(20.dp)) }
                item{
                    Row(Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center) {
                        Box(modifier=Modifier
                            .background(Color.White)
                            .width(100.dp)
                            .height(50.dp)
                            .border(2.dp, Color.Black),
                            contentAlignment = Alignment.Center
                        ){
                            Text(
                                text = "Actividades",
                                textAlign = TextAlign.Center,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.width(100.dp)
                            )
                        }
                        Box(modifier=Modifier
                            .background(Color.White)
                            .width(120.dp)
                            .height(50.dp)
                            .border(2.dp, Color.Black),
                            contentAlignment = Alignment.Center
                        ){
                            Text(
                                text = "Predecesor",
                                textAlign = TextAlign.Center,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.width(100.dp)
                            )
                        }
                        Box(modifier=Modifier
                            .background(Color.White)
                            .width(120.dp)
                            .height(50.dp)
                            .border(2.dp, Color.Black),
                            contentAlignment = Alignment.Center
                        ){
                            Text(
                                text = "Duracion",
                                textAlign = TextAlign.Center,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.width(100.dp)
                            )
                        }
                    }
                }
                items(ListaActividades.size) { index ->
                    Row(Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center) {
                        Box(modifier=Modifier
                            .background(Color.White)
                            .width(100.dp)
                            .height(50.dp)
                            .border(2.dp, Color.Black),
                            contentAlignment = Alignment.Center
                        ){
                            val acti: Actividad = grafo.getActividadPorPosicion(index)
                            Text(
                                text = "${acti.getActividad()}.",
                                textAlign = TextAlign.Center,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.width(100.dp)
                            )
                        }
                        Box(modifier=Modifier
                            .background(Color.White)
                            .width(120.dp)
                            .height(50.dp)
                            .border(2.dp, Color.Black),
                            contentAlignment = Alignment.Center
                        ){

                            Text(
                                text = "${grafo.getPredecesoresPorPosicion(index)}",
                                textAlign = TextAlign.Center,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.width(100.dp)
                            )
                        }
                        Box(modifier=Modifier
                            .background(Color.White)
                            .width(120.dp)
                            .height(50.dp)
                            .border(2.dp, Color.Black),
                            contentAlignment = Alignment.Center
                        ){
                            val acti: Actividad = grafo.getActividadPorPosicion(index)
                            Text(
                                text = "${acti.getDuracion()}",
                                textAlign = TextAlign.Center,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.width(100.dp)
                            )
                        }
                    }
                }
                item { Spacer(Modifier.height(10.dp)) }
                item{
                    Row(Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center) {
                        Box(
                            modifier = Modifier
                                .background(Color.White)
                                .width(50.dp)
                                .height(50.dp)
                                .border(2.dp, Color.Black),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "ES",
                                textAlign = TextAlign.Center,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.width(100.dp)
                            )
                        }
                        Box(
                            modifier = Modifier
                                .background(Color.White)
                                .width(50.dp)
                                .height(50.dp)
                                .border(2.dp, Color.Black),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "EF",
                                textAlign = TextAlign.Center,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.width(100.dp)
                            )
                        }
                        Box(
                            modifier = Modifier
                                .background(Color.White)
                                .width(50.dp)
                                .height(50.dp)
                                .border(2.dp, Color.Black),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "LS",
                                textAlign = TextAlign.Center,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.width(100.dp)
                            )
                        }
                        Box(
                            modifier = Modifier
                                .background(Color.White)
                                .width(50.dp)
                                .height(50.dp)
                                .border(2.dp, Color.Black),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "LF",
                                textAlign = TextAlign.Center,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.width(100.dp)
                            )
                        }
                        Box(
                            modifier = Modifier
                                .background(Color.White)
                                .width(70.dp)
                                .height(50.dp)
                                .border(2.dp, Color.Black),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Holgura",
                                textAlign = TextAlign.Center,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.width(100.dp)
                            )
                        }
                    }
                }
                items(ListaActividades.size){ index->
                    // dentro del item { ... } donde rellenas la cabecera y filas
                    val listaES = grafo.calcularES()
                    val listaEF = grafo.calcularEF()
                    val listaLS = grafo.calcularLS()
                    val listaLF = grafo.calcularLF()
                    val listaHolgura = grafo.calcularHolguras()

                    Row(Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center) {
                        Box(
                            modifier = Modifier
                                .background(Color.White)
                                .width(50.dp)
                                .height(50.dp)
                                .border(2.dp, Color.Black),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${listaES[index]}",
                                textAlign = TextAlign.Center,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Box(
                            modifier = Modifier
                                .background(Color.White)
                                .width(50.dp)
                                .height(50.dp)
                                .border(2.dp, Color.Black),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${listaEF[index]}",
                                textAlign = TextAlign.Center,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Box(
                            modifier = Modifier
                                .background(Color.White)
                                .width(50.dp)
                                .height(50.dp)
                                .border(2.dp, Color.Black),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${listaLS[index]}",
                                textAlign = TextAlign.Center,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.width(100.dp)
                            )
                        }
                        Box(
                            modifier = Modifier
                                .background(Color.White)
                                .width(50.dp)
                                .height(50.dp)
                                .border(2.dp, Color.Black),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${listaLF[index]}",
                                textAlign = TextAlign.Center,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.width(100.dp)
                            )
                        }
                        Box(
                            modifier = Modifier
                                .background(Color.White)
                                .width(70.dp)
                                .height(50.dp)
                                .border(2.dp, Color.Black),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${listaHolgura[index]}",
                                textAlign = TextAlign.Center,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.width(100.dp)
                            )
                        }
                    }
                }
            }
        }
    }
    LaunchedEffect(grafo.cantidadActividades()) {
        if (grafo.cantidadActividades() > 0) {
            listState.animateScrollToItem(grafo.cantidadActividades() - 1)
        }
    }
}
