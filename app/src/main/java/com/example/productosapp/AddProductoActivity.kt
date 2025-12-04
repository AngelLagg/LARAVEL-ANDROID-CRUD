package com.example.productosapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import android.app.Activity


class AddProductoActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AddProductoScreen(onFinish = {
                setResult(Activity.RESULT_OK)
                finish()
            })
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddProductoScreen(onFinish: () -> Unit) {

    val context = LocalContext.current

    var nombre by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }

    Column(Modifier.padding(20.dp)) {

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = descripcion,
            onValueChange = { descripcion = it },
            label = { Text("Descripción") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = precio,
            onValueChange = { precio = it },
            label = { Text("Precio") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val prod = Producto(
                    id = null,
                    name = nombre,
                    description = descripcion,
                    price = precio
                )

                RetrofitClient.api.crearProducto(prod)
                    .enqueue(object : Callback<Producto> {
                        override fun onResponse(
                            call: Call<Producto>,
                            response: Response<Producto>
                        ) {
                            Toast.makeText(
                                context,
                                "Producto agregado",
                                Toast.LENGTH_SHORT
                            ).show()

                            onFinish()
                        }

                        override fun onFailure(call: Call<Producto>, t: Throwable) {
                            t.printStackTrace()
                            Toast.makeText(
                                context,
                                "Error al guardar",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    })
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp)
        ) {
            Text("Guardar")
        }
    }
}
