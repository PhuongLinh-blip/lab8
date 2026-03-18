package com.example.lab8

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apiapp.ProductAdapter
import com.example.lab8.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()
    private lateinit var adapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = ProductAdapter { product -> openDetail(product) }

        binding.rvProducts.layoutManager = LinearLayoutManager(this)
        binding.rvProducts.adapter = adapter


        observeViewModel()
        viewModel.loadProducts()
    }

    private fun observeViewModel() {
        // Theo dõi danh sách sản phẩm
        viewModel.products.observe(this) { list ->
            adapter.submitList(list)
        }

        // Theo dõi trạng thái loading để hiện/ẩn ProgressBar
        viewModel.isLoading.observe(this) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }

        // Theo dõi lỗi (nếu có)
        viewModel.error.observe(this) { err ->
            err?.let {
                Toast.makeText(this, it, Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun openDetail(product: Product) {
        // Hiện thông báo khi click vào item (có thể mở Activity mới ở đây)
        Toast.makeText(this, product.title, Toast.LENGTH_SHORT).show()
    }
}