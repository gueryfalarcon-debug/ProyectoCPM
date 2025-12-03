package com.elpato.calculadoracpmpert.CPM

import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun CPMDatos(navController: NavController){
    var contador by remember { mutableStateOf(1) }
    val listState = rememberLazyListState()
    val listaPredecesores = remember { mutableStateListOf("") }
    val listaDuracion = remember { mutableStateListOf("") }

    Box(modifier=Modifier
        .fillMaxSize()
        .background(Color(0xFF00FFF6))
        .padding(10.dp,30.dp,10.dp,40.dp)
    ){
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Calculadora\nCPM",
                lineHeight = 50.sp,
                textAlign = TextAlign.Center,
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold
            )
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ){

                Text(
                    text = "Actividades",
                    textAlign = TextAlign.Center,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.width(100.dp)
                )
                Spacer(Modifier.width(20.dp))
                Text(
                    text = "Predecesor",
                    textAlign = TextAlign.Center,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.width(100.dp)
                )
                Spacer(Modifier.width(18.dp))
                Text(
                    text = "Duracion",
                    textAlign = TextAlign.Center,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.width(100.dp)
                )

            }
            LazyColumn(state = listState
            ) {
                items(contador) { index ->
                    Row(Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center) {
                        Box(Modifier
                            .width(110.dp)
                            .background(Color.Transparent),
                            contentAlignment = Alignment.Center
                        ){
                            Text(
                                text = "${letraActividad(index)}.",
                                textAlign = TextAlign.Center,
                                fontSize = 20.sp,
                            )
                        }
                        Spacer(Modifier.width(10.dp))
                        TextField(
                            value = listaPredecesores[index],
                            onValueChange = { nuevo -> listaPredecesores[index] = nuevo.uppercase() },
                            singleLine = true,
                            textStyle = TextStyle(
                                textAlign = TextAlign.Center,
                                fontSize = 20.sp,
                                fontFamily = FontFamily.Serif,
                                color = Color.Black,
                            ),
                            modifier = Modifier
                                .width(110.dp),
                            colors = TextFieldDefaults.colors(
                                focusedTextColor = Color.Black,          // texto cuando está enfocado
                                unfocusedTextColor = Color.DarkGray,     // texto cuando no está enfocado
                                focusedContainerColor = Color.White,     // fondo cuando está enfocado
                                unfocusedContainerColor = Color.LightGray, // fondo cuando no está enfocado
                                cursorColor = Color.Black,                 // color del cursor
                                focusedIndicatorColor = Color.Black,      // línea inferior en foco
                                unfocusedIndicatorColor = Color.Transparent     // línea inferior sin foco
                            )

                        )
                        Spacer(Modifier.width(10.dp))
                        TextField(
                            value = listaDuracion[index],
                            onValueChange = { nuevo -> listaDuracion[index] = nuevo },
                            modifier = Modifier.width(110.dp),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            textStyle = TextStyle(
                                textAlign = TextAlign.Center,
                                fontSize = 20.sp,
                                fontFamily = FontFamily.Serif,
                                color = Color.Black
                            ),
                            colors = TextFieldDefaults.colors(
                                focusedTextColor = Color.Black,          // texto cuando está enfocado
                                unfocusedTextColor = Color.DarkGray,     // texto cuando no está enfocado
                                focusedContainerColor = Color.White,     // fondo cuando está enfocado
                                unfocusedContainerColor = Color.LightGray, // fondo cuando no está enfocado
                                cursorColor = Color.Black,                 // color del cursor
                                focusedIndicatorColor = Color.Black,      // línea inferior en foco
                                unfocusedIndicatorColor = Color.Transparent     // línea inferior sin foco
                            )
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                }
                item{
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Button(onClick = { if (contador < 27) contador++
                            listaPredecesores.add("")
                            listaDuracion.add("")}) {
                            Text("Añadir actividad")
                        }
                        Spacer(Modifier.width(10.dp))
                        Button(onClick = { if (contador > 1) contador--
                            listaPredecesores.removeAt(contador)
                            listaDuracion.removeAt(contador)}) {
                            Text("Reducir actividad")
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Box(Modifier
                        .fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ){
                        Button(onClick = {
                            TablaCPM(listaPredecesores, listaDuracion)
                            navController.navigate("tablaCPM")
                        }) {
                            Text("Crear tabla")
                        }
                    }
                }
            }
        }
    }
    LaunchedEffect(contador) {
        if (contador > 0) {
            listState.animateScrollToItem(contador)
        }
    }
}

fun letraActividad(indice: Int): String {
    return ('A'.code + indice).toChar().toString()
}
