package com.example.api_parcial1 // Asegúrate que el paquete coincida

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.compose.ui.semantics.text
import androidx.recyclerview.widget.RecyclerView
import com.example.apiparcial1.User // Asegúrate que la importación de User sea correcta

class UserAdapter(
    private var users: List<User>, // Cambiado a var para poder actualizarla con el filtro
    private val itemClickListener: OnItemClickListener
) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    interface OnItemClickListener {
        fun onItemClick(user: User)
    }

    // Lista original para mantener todos los usuarios (necesaria para el filtro)
    private var originalUsers: List<User> = users

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_user, parent, false)
        return UserViewHolder(view)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = users[position]
        holder.bind(user)
    }

    override fun getItemCount(): Int = users.size

    inner class UserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameTextView: TextView = itemView.findViewById(R.id.textViewName)
        private val emailTextView: TextView = itemView.findViewById(R.id.textViewEmail)
        private val cityTextView: TextView = itemView.findViewById(R.id.textViewCity) // Referencia al nuevo TextView

        init {
            itemView.setOnClickListener {
                val position = bindingAdapterPosition // Usar bindingAdapterPosition es más seguro
                if (position != RecyclerView.NO_POSITION) {
                    itemClickListener.onItemClick(users[position])
                }
            }
        }

        fun bind(user: User) {
            nameTextView.text = user.name
            emailTextView.text = user.email
            cityTextView.text = user.address.city // Muestra la ciudad
        }
    }

    // Método para actualizar la lista filtrada
    fun submitList(filteredList: List<User>) {
        users = filteredList
        notifyDataSetChanged() // Notificar al adaptador para que se redibuje
    }

    // Método para obtener la lista original (útil para el filtrado)
    fun getOriginalList(): List<User> {
        return originalUsers
    }

    // Método para actualizar la lista original si es necesario (ej. al recargar datos)
    fun updateOriginalList(newOriginalUsers: List<User>) {
        originalUsers = newOriginalUsers
        users = newOriginalUsers // Inicialmente, la lista mostrada es la original
        notifyDataSetChanged()
    }
}

