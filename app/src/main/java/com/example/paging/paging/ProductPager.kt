package com.example.paging.paging

import android.graphics.pdf.PdfDocument
import androidx.paging.Pager
import androidx.paging.PagingConfig
import com.example.paging.models.Product

class ProductPager {
    fun getProduct(): Pager<Int , Product>{
        return Pager(PagingConfig(pageSize = 10)){
            ProductPagingSource()

        }
    }
}
//paaging source connected to pagger to become the function smooth