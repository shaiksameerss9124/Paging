package com.example.paging

import com.example.paging.models.Product
import com.example.paging.models.ProductResponse
import io.ktor.client.call.body
import io.ktor.client.request.get

suspend fun fetchAllProducts(): List<Product>{
  val response = KtorClientInstance.cilent.get("https://dummyjson.com/products?limit=0")
      .body<ProductResponse>()
    return response.products
}