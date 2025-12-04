package com.example.productosapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ProductosScreen() }
    }
}

@Composable
fun ProductosScreen() {

    val context = LocalContext.current
    var lista by remember { mutableStateOf(listOf<Producto>()) }
    var refrescar by remember { mutableStateOf(false) }

    fun cargar() {
        RetrofitClient.api.getProductos()
            .enqueue(object : Callback<List<Producto>> {
                override fun onResponse(call: Call<List<Producto>>, response: Response<List<Producto>>) {
                    lista = response.body() ?: emptyList()
                }
                override fun onFailure(call: Call<List<Producto>>, t: Throwable) {
                    t.printStackTrace()
                }
            })
    }
    LaunchedEffect(refrescar) { cargar() }


    val activity = context as ComponentActivity
    DisposableEffect(Unit) {
        val callback = object : androidx.lifecycle.DefaultLifecycleObserver {
            override fun onResume(owner: androidx.lifecycle.LifecycleOwner) {
                refrescar = !refrescar
            }
        }
        activity.lifecycle.addObserver(callback)

        onDispose {
            activity.lifecycle.removeObserver(callback)
        }
    }

    Column(Modifier.padding(20.dp)) {
        Button(
            onClick = {
                context.startActivity(Intent(context, AddProductoActivity::class.java))
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agregar Producto")
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {
            items(lista) { prod ->
                Card(
                    Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Column(Modifier.padding(16.dp)) {

                        Text("ID: ${prod.id}")
                        Text("Nombre: ${prod.name}")
                        Text("Descripción: ${prod.description}")
                        Text("Precio: ${prod.price}")

                        Spacer(Modifier.height(10.dp))

                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {

                            Button(onClick = {
                                val i = Intent(context, UpdateProductoActivity::class.java)
                                i.putExtra("id", prod.id)
                                i.putExtra("name", prod.name)
                                i.putExtra("description", prod.description)
                                i.putExtra("price", prod.price)
                                context.startActivity(i)
                            }) {
                                Text("Editar")
                            }

                            Button(onClick = {
                                RetrofitClient.api.borrarProducto(prod.id!!)
                                    .enqueue(object : Callback<Void> {
                                        override fun onResponse(call: Call<Void>, response: Response<Void>) {
                                            Toast.makeText(context, "Producto eliminado", Toast.LENGTH_SHORT).show()
                                            refrescar = !refrescar
                                        }
                                        override fun onFailure(call: Call<Void>, t: Throwable) {
                                            t.printStackTrace()
                                        }
                                    })
                            }) {
                                Text("Eliminar")
                            }
                        }
                    }
                }
            }
        }
    }
}
