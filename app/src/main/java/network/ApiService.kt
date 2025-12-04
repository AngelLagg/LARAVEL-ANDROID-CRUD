package com.example.productosapp

import retrofit2.Call
import retrofit2.http.*

interface ApiService {

    @GET("productos")
    fun getProductos(): Call<List<Producto>>

    @POST("productos")
    fun crearProducto(@Body producto: Producto): Call<Producto>

    @GET("productos/{id}")
    fun getProducto(@Path("id") id: Int): Call<Producto>

    @PUT("productos/{id}")
    fun actualizarProducto(@Path("id") id: Int, @Body producto: Producto): Call<Producto>

    @DELETE("productos/{id}")
    fun borrarProducto(@Path("id") id: Int): Call<Void>
}

