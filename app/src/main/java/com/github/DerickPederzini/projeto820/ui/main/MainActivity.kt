package com.github.DerickPederzini.projeto820.ui.main

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.github.DerickPederzini.projeto820.databinding.ActivityMainBinding
import com.github.DerickPederzini.projeto820.ui.adapter.MainListAdapter
import com.github.DerickPederzini.projeto820.ui.form.FormActivity
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()
    private lateinit var adapter: MainListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = MainListAdapter(
            listOf(),
            onEdit = { address ->
                //abrir formulario em modo edicao
                val intent = Intent(this, FormActivity::class.java).apply {

                }
                startActivity(intent)
            },
            onDelete = { address ->
                address.id?.let { id ->
                    viewModel.deleteAddress(id)
                }
            }
        )

        binding.recyclerViewAddresses.layoutManager =
            LinearLayoutManager(this)
        binding.recyclerViewAddresses.adapter = adapter
        binding.fabAddEndereco.setOnClickListener {
            startActivity(
                Intent(
                    this,
                    FormActivity::class.java
                )
            )
        }
        observeViewModel()
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.state.collectLatest { state ->
                when (state) {
                    is UiState.Loading -> {

                    }

                    is UiState.Success -> {
                        adapter.updateData(state.enderecos)
                    }

                    is UiState.Error -> {
                        Toast.makeText(this@MainActivity, state.mensagem, Toast.LENGTH_LONG).show()
                    }
                }
            }
        }

    }

    override fun onResume() {
        super.onResume()
        viewModel.loadAddresses()

    }


}