package com.example.api_parcial1

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView // Importar SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.apiparcial1.User
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.Locale // Para el manejo de mayúsculas/minúsculas en el filtro

class MainActivity : AppCompatActivity(), UserAdapter.OnItemClickListener {

    private lateinit var recyclerView: RecyclerView
    private lateinit var userAdapter: UserAdapter
    private lateinit var searchView: SearchView // Declarar SearchView

    // Mantenemos una copia de la lista original de usuarios para el filtrado
    private var originalUsersList = mutableListOf<User>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerViewUsers)
        searchView = findViewById(R.id.searchView) // Inicializar SearchView
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Inicialmente, el adaptador se crea con una lista vacía.
        // Se le pasará la lista original cuando se obtenga de la API.
        userAdapter = UserAdapter(emptyList(), this)
        recyclerView.adapter = userAdapter

        setupSearchView()
        fetchUsersFromApi()
    }

    private fun fetchUsersFromApi() {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val apiService = retrofit.create(ApiService::class.java)

        apiService.getUsers().enqueue(object : Callback<List<User>> {
            override fun onResponse(call: Call<List<User>>, response: Response<List<User>>) {
                if (response.isSuccessful) {
                    val fetchedUsers = response.body()
                    fetchedUsers?.let {
                        originalUsersList.clear()
                        originalUsersList.addAll(it)
                        // Actualizar la lista original y la mostrada en el adaptador
                        userAdapter.updateOriginalList(originalUsersList.toList()) // Pasa una copia inmutable

                        it.forEach { user ->
                            Log.d("API_CALL", "User: ${user.name}, Email: ${user.email}, City: ${user.address.city}")
                        }
                    }
                } else {
                    Log.e("API_CALL", "Error: ${response.code()} - ${response.message()}")
                }
            }

            override fun onFailure(call: Call<List<User>>, t: Throwable) {
                Log.e("API_CALL", "Failure: ${t.message}", t)
            }
        })
    }

    private fun setupSearchView() {
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                // Opcional: puedes manejar la acción de "submit" si lo deseas
                filterUsers(query)
                return false // false si quieres que el SearchView maneje la acción por defecto
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterUsers(newText)
                return true
            }
        })
    }

    private fun filterUsers(query: String?) {
        val searchText = query?.trim()?.lowercase(Locale.getDefault()) ?: ""

        if (searchText.isEmpty()) {
            userAdapter.submitList(userAdapter.getOriginalList()) // Mostrar todos si la búsqueda está vacía
        } else {
            val filteredList = userAdapter.getOriginalList().filter { user ->
                val nameMatches = user.name.lowercase(Locale.getDefault()).contains(searchText)
                val cityMatches = user.address.city.lowercase(Locale.getDefault()).contains(searchText)
                nameMatches || cityMatches
            }
            userAdapter.submitList(filteredList)
        }
    }

    override fun onItemClick(user: User) {
        val intent = Intent(this, UserDetailActivity::class.java).apply {
            putExtra("name", user.name)
            putExtra("email", user.email)
            putExtra("address_street", user.address.street)
            putExtra("address_suite", user.address.suite)
            putExtra("address_city", user.address.city)
            putExtra("address_zipcode", user.address.zipcode)
            putExtra("phone", user.phone)
            putExtra("company_name", user.company.name)
        }
        startActivity(intent)
    }
}

