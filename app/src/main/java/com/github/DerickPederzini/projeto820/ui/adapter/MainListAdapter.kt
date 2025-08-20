package com.github.DerickPederzini.projeto820.ui.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.github.DerickPederzini.projeto820.data.model.Endereco
import com.github.DerickPederzini.projeto820.databinding.ItemEnderecoBinding

class MainListAdapter (
    private var itens: List<Endereco>,
    private val onEdit: (Endereco) -> Unit,
    private val onDelete: (Endereco) -> Unit
    ) : RecyclerView.Adapter<MainListAdapter.AddressViewHolder> (){

    class AddressViewHolder(val binding : ItemEnderecoBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AddressViewHolder {
        val binding = ItemEnderecoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AddressViewHolder(binding)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: AddressViewHolder, position: Int) {
        val item = itens[position]
        holder.binding.txtUserName.text = item.nomeUsuario
        holder.binding.txtAddress.text = "${item.logradouro}, ${item.bairro}, ${item.cidade} - ${item.uf}"
        holder.binding.txtTipo.text = "Tipo: ${item.tipo}"
        holder.binding.btnEdit.setOnClickListener {
            onEdit(item) }
        holder.binding.btnDelete.setOnClickListener {
            onDelete(item) }
    }

    override fun getItemCount() = itens.size

    fun updateData(newList: List<Endereco>) {
        itens = newList
        notifyDataSetChanged()
    }


}