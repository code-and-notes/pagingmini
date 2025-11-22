package com.android.learning.pagingmini.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.AsyncImage
import com.android.learning.pagingmini.db.entity.ProductDTO
import com.android.learning.pagingmini.ui.FetchType
import com.android.learning.pagingmini.ui.viewmodels.MainViewModel


@Composable
fun ProductScreen(modifier: Modifier,viewModel: MainViewModel){
    val fetchType: FetchType by viewModel.fetchType.collectAsState()
    val products = if(fetchType == FetchType.PAGING_SOURCE){
        viewModel.getProductsFromPagingSource().collectAsLazyPagingItems()
    }else{
        viewModel.getProductsFromRemoteMediator().collectAsLazyPagingItems()
    }
    Column(modifier = modifier.padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

        Text("Fetch type is $fetchType")
        Button(onClick = {viewModel.toggleFetchType()}) {
            Text("Click to change fetch type")
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(3.dp)) {
            items(products.itemCount){index ->
                val item = products[index]
                if(item!=null) ProductItem(item)

            }

        }

    }

}

@Composable
fun ProductItem(productDTO: ProductDTO){
    Row() {
        AsyncImage(
            model =  productDTO.thumbnail,
            contentScale = ContentScale.Fit,
            contentDescription = "Product Image"
        )
        Column() {
            Text(productDTO.title, fontSize = 30.sp)
            Text(productDTO.description, maxLines = 2, fontSize = 15.sp)
            Row() {
                Text("Price ${productDTO.price}")
                Text("Discount ${productDTO.discountPercentage}")
            }
        }
    }
}