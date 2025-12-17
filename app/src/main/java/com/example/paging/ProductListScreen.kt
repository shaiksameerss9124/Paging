package com.example.paging

import android.R
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.AsyncImage
import com.example.paging.models.Product
import org.jetbrains.annotations.Async
import java.nio.file.WatchEvent

@Composable
fun productlistscreen(viewModel: ProductViewModel){

val productitem = viewModel.productflow.collectAsLazyPagingItems()
    LazyColumn(modifier = Modifier.padding(8.dp)){
        items(productitem.itemCount){
            index ->
            productitem[index]?.let {
                Productitem(product=it)
            }
        }


    }
}//function
//lazypaginig is used to show only the what content and how much content it is required
@Composable
fun Productitem(product : Product){
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 4.dp)
    ) {
        Column(modifier = Modifier
            .padding(16.dp)) {
            AsyncImage(
                model = product.thumbnail,
                contentDescription = "Product image for ${product.title}",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                contentScale = ContentScale.Crop

            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(product.title,style= MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text("price:${product.price}" , style = MaterialTheme.typography.bodyMedium)

        }

    }

}