package com.android.learning.pagingmini.ui.activities

import android.os.Bundle
import android.util.Log
import android.util.Log.v
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.android.learning.pagingmini.ui.theme.PagingminiTheme
import dagger.hilt.android.AndroidEntryPoint
import androidx.activity.viewModels
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.input.key.Key.Companion.D
import androidx.compose.ui.input.key.Key.Companion.Home
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.sp
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.AsyncImage
import com.android.learning.pagingmini.data.ProductDTO
import com.android.learning.pagingmini.R
import com.android.learning.pagingmini.ui.MainViewModel


@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    val vm: MainViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PagingminiTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Home(
                        modifier = Modifier.padding(innerPadding),
                        vm
                    )
                }
            }
        }
    }
}

@Composable
fun Home(modifier: Modifier = Modifier,vm: MainViewModel) {
    var expanded by remember { mutableStateOf(false) }
    val products = vm.productsFromPaging.collectAsLazyPagingItems()
    val productsFromRemoteMediator =vm.productsFromRemoteMediator.collectAsLazyPagingItems()
    Column(
        modifier = modifier
            .padding(20.dp)
            .fillMaxSize(),  // Added: Fill available space
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // Wrap in Box so DropdownMenu positions correctly relative to trigger
        Box {
            // This is the TRIGGER - clickable to show dropdown
            Text(
                text = "Load Paging Data ▼",
                modifier = Modifier.clickable { expanded = true }  // 👈 THIS WAS MISSING!
            )

            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                DropdownMenuItem(text = { Text("Load using Paging") }, onClick = {
                    expanded = false
                    vm.updateDataTypeToPaging()
                })
                DropdownMenuItem(text = { Text("Load using remote mediator") }, onClick = {
                    expanded = false
                    vm.updateDataTypeToRemote()
                })
            }
        }
        
        // Handle Load States
        when (products.loadState.refresh) {
            is LoadState.Loading -> {
                CircularProgressIndicator()
                Text("Loading products...")
            }
            is LoadState.Error -> {
                val error = (products.loadState.refresh as LoadState.Error).error
                Text("Error: ${error.localizedMessage}", color = androidx.compose.ui.graphics.Color.Red)
                Log.e("PagingError", "Load error", error)
            }
            is LoadState.NotLoading -> {
                if (products.itemCount == 0) {
                    Text("No products found")
                }
            }
        }
        
        LazyColumn(
            modifier = Modifier.fillMaxSize(),  // Added: Fill remaining space
            horizontalAlignment = Alignment.CenterHorizontally, 
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            items(products.itemCount) { index ->
                val item = products[index]
                if (item != null) ProductScreenItem(item)
            }
            
            // Show loading indicator when loading more pages
            if (products.loadState.append is LoadState.Loading) {
                item {
                    CircularProgressIndicator()
                }
            }
        }
    }
}

sealed class DataType(val label: String) {
    object Paging : DataType("Load using Paging")
    object RemoteMediator : DataType("Load using remote mediator")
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
    }}