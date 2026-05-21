package com.example.myapplication

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.data.Resource
import com.example.myapplication.databinding.ActivityMainBinding
import com.example.myapplication.ui.detail.ProductDetailActivity
import com.example.myapplication.ui.list.ProductAdapter
import com.example.myapplication.ui.list.ProductListViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: ProductListViewModel by viewModels()

    private val adapter = ProductAdapter { product ->
        startActivity(ProductDetailActivity.newIntent(this, product.id))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyInsets()

        setSupportActionBar(binding.toolbar)

        binding.postsRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.postsRecyclerView.adapter = adapter
        binding.retryButton.setOnClickListener { viewModel.loadProducts() }

        observeViewModel()
    }

    private fun observeViewModel() {
        viewModel.products.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> render(loading = true)
                is Resource.Success -> {
                    render()
                    adapter.submitList(resource.data)
                }
                is Resource.Error -> render(error = resource.message)
            }
        }
    }

    private fun render(loading: Boolean = false, error: String? = null) {
        binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        binding.errorContainer.visibility = if (error != null) View.VISIBLE else View.GONE
        binding.errorText.text = error
        binding.postsRecyclerView.visibility =
            if (!loading && error == null) View.VISIBLE else View.GONE
    }

    private fun applyInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.postsRecyclerView) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.updatePadding(left = bars.left, right = bars.right, bottom = bars.bottom)
            insets
        }
    }
}
