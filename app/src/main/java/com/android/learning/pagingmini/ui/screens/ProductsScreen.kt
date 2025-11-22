package com.android.learning.pagingmini.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.AsyncImage
import com.android.learning.pagingmini.R
import com.android.learning.pagingmini.db.entity.ProductDTO
import com.android.learning.pagingmini.ui.viewmodels.MainViewModel
import kotlin.collections.emptyList

@Composable
fun ProductsScreen(modifier: Modifier, viewModel: MainViewModel){

    val products = viewModel.getProductsByRemoteMediator().collectAsLazyPagingItems()

    Column(modifier = modifier.padding(10.dp) ) {
        Button(onClick = {viewModel.getAndSaveProducts()}) {
            Text("Save and Get Products")
        }
        LazyColumn(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(2.dp)) {
            items(products.itemCount){index->
                val item = products[index]
                if (item!=null) ProductScreenItem(item)
            }
        }

    }
}

@Composable
fun ProductScreenItem(product: ProductDTO){
    Row(
        horizontalArrangement = Arrangement.Start
    ){
        AsyncImage(
            model = product.thumbnail,
            contentDescription = "Product Image",
            placeholder = painterResource(R.drawable.ic_launcher_background),
            contentScale = ContentScale.Fit,
            modifier = Modifier.padding(5.dp).weight(1f)
        )
        Column(
            verticalArrangement = Arrangement.Top,
            modifier = Modifier.weight(2f)
        ) {
            Text(product.title, fontSize = 30.sp,)
            Text(product.description, fontSize = 15.sp)
            Row() {
                Text("${product.price}", modifier = Modifier.weight(1f))
                Spacer(modifier = Modifier.weight(1f))
                Text("${product.discountPercentage}", modifier = Modifier.weight(1f))
            }
        }
    }
}