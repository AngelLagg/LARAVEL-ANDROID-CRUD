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

class UpdateProductoActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        val id = intent.getIntExtra("id", -1)
        val name = intent.getStringExtra("name") ?: ""
        val description = intent.getStringExtra("description") ?: ""
        val price = intent.getStringExtra("price") ?: ""

        setContent {
            UpdateProductoScreen(
                id = id,
                oldName = name,
                oldDescription = description,
                oldPrice = price,
                onFinish = { finish() }
            )
        }
    }
}

@Composable
fun UpdateProductoScreen(
    id: Int,
    oldName: String,
    oldDescription: String,
    oldPrice: String,
    onFinish: () -> Unit
) {
    val context = LocalContext.current

    var name by remember { mutableStateOf(oldName) }
    var description by remember { mutableStateOf(oldDescription) }
    var price by remember { mutableStateOf(oldPrice) }

    Column(Modifier.padding(20.dp)) {

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Descripción") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = price,
            onValueChange = { price = it },
            label = { Text("Precio") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                val prod = Producto(
                    id = id,
                    name = name,
                    description = description,
                    price = price
                )

                RetrofitClient.api.actualizarProducto(id, prod)
                    .enqueue(object : Callback<Producto> {
                        override fun onResponse(
                            call: Call<Producto>,
                            response: Response<Producto>
                        ) {
                            Toast.makeText(
                                context,
                                "Producto actualizado",
                                Toast.LENGTH_SHORT
                            ).show()
                            onFinish()
                        }

                        override fun onFailure(call: Call<Producto>, t: Throwable) {
                            t.printStackTrace()
                        }
                    })
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Actualizar")
        }
    }
}

