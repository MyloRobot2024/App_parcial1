package com.example.api_parcial1 // O el paquete que estés usando

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.semantics.text

// import com.example.apiparcial1.User // Si decides pasar el objeto User como Parcelable
// import com.google.gson.Gson // Si decides deserializar desde JSON

class UserDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_detail) // Necesitas crear este layout

        // Referencias a los TextViews en activity_user_detail.xml
        val nameTextView: TextView = findViewById(R.id.detailTextViewName)
        val emailTextView: TextView = findViewById(R.id.detailTextViewEmail)
        val addressTextView: TextView = findViewById(R.id.detailTextViewAddress)
        val phoneTextView: TextView = findViewById(R.id.detailTextViewPhone)
        val companyTextView: TextView = findViewById(R.id.detailTextViewCompany)

        // Obtener datos del Intent
        val name = intent.getStringExtra("name")
        val email = intent.getStringExtra("email")
        // Recuperar los campos individuales de la dirección
        val street = intent.getStringExtra("address_street")
        val suite = intent.getStringExtra("address_suite")
        val city = intent.getStringExtra("address_city")
        val zipcode = intent.getStringExtra("address_zipcode")
        val phone = intent.getStringExtra("phone")
        val companyName = intent.getStringExtra("company_name")

        // Construir la cadena de dirección completa
        val fullAddress = "$street, $suite, $city, $zipcode"

        // Establecer los datos en los TextViews
        nameTextView.text = "Name: $name"
        emailTextView.text = "Email: $email"
        addressTextView.text = "Address: $fullAddress"
        phoneTextView.text = "Phone: $phone"
        companyTextView.text = "Company: $companyName"

        // Si hubieras pasado el objeto User como Parcelable:
        // val user = intent.getParcelableExtra<User>("USER_KEY") // "USER_KEY" es la clave que usaste en putExtra
        // user?.let {
        //     nameTextView.text = "Name: ${it.name}"
        //     emailTextView.text = "Email: ${it.email}"
        //     // ... y así sucesivamente
        // }

        // Si hubieras pasado el objeto User como JSON String:
        // val userJson = intent.getStringExtra("user_details")
        // userJson?.let {
        //     val user = Gson().fromJson(it, User::class.java)
        //     nameTextView.text = "Name: ${user.name}"
        //     // ...
        // }
    }
}
