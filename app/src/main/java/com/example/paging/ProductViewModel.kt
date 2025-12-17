package com.example.paging

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.paging.paging.ProductPager

class ProductViewModel(repo: ProductPager = ProductPager()): ViewModel() {
    val productflow = repo.getProduct().flow.cachedIn(viewModelScope)

}