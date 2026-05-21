package com.example.myapplication.ui.detail

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import coil.load
import com.example.myapplication.R
import com.example.myapplication.data.Resource
import com.example.myapplication.databinding.ActivityProductDetailBinding
import java.text.NumberFormat
import java.util.Locale

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailBinding
    private val viewModel: ProductDetailViewModel by viewModels()
    private val currency: NumberFormat = NumberFormat.getCurrencyInstance(Locale.US)

    private var productId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityProductDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyInsets()

        binding.toolbar.setNavigationOnClickListener { finish() }
        binding.detailRetryButton.setOnClickListener { viewModel.loadProduct(productId) }
        binding.addToCartButton.setOnClickListener {
            Toast.makeText(this, R.string.action_add_to_cart, Toast.LENGTH_SHORT).show()
        }

        observeViewModel()

        productId = intent.getIntExtra(EXTRA_PRODUCT_ID, -1)
        if (productId == -1) {
            finish()
            return
        }
        if (savedInstanceState == null) {
            viewModel.loadProduct(productId)
        }
    }

    private fun observeViewModel() {
        viewModel.product.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> render(loading = true)
                is Resource.Success -> {
                    render()
                    val product = resource.data
                    binding.detailImage.load(product.image) { crossfade(true) }
                    binding.detailCategory.text = product.category
                    binding.detailTitle.text = product.title
                    binding.detailPrice.text = currency.format(product.price)
                    binding.detailRating.text = getString(
                        R.string.label_rating, product.rating.rate, product.rating.count
                    )
                    binding.detailDescription.text = product.description
                }
                is Resource.Error -> render(error = resource.message)
            }
        }
    }

    private fun render(loading: Boolean = false, error: String? = null) {
        binding.detailProgressBar.visibility = if (loading) View.VISIBLE else View.GONE
        binding.detailErrorContainer.visibility = if (error != null) View.VISIBLE else View.GONE
        binding.detailErrorText.text = error
        binding.contentScroll.visibility =
            if (!loading && error == null) View.VISIBLE else View.GONE
    }

    private fun applyInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.contentScroll) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.updatePadding(left = bars.left, right = bars.right, bottom = bars.bottom)
            insets
        }
    }

    companion object {
        private const val EXTRA_PRODUCT_ID = "extra_product_id"

        fun newIntent(context: Context, productId: Int): Intent =
            Intent(context, ProductDetailActivity::class.java).apply {
                putExtra(EXTRA_PRODUCT_ID, productId)
            }
    }
}
