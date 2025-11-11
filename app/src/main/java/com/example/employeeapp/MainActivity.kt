package com.example.employeeapp

import android.content.Intent
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.employeeapp.databinding.ActivityMainBinding
import com.example.employeeapp.model.EmployeeResponse
import com.example.employeeapp.network.ApiClient
import retrofit2.Call
import retrofit2.Response
//import javax.security.auth.callback.Callback
import retrofit2.Callback

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // api client
    // digunakan untuk call api yang sudah dibuat

    private val apiClient = ApiClient.getInstance()




    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        getAllEmployee() // panggil di sini
    }
    private fun getAllEmployee(){
        val response = apiClient.getAllEmployee()

        response.enqueue(object : Callback<EmployeeResponse> {
            override fun onResponse(p0: Call<EmployeeResponse?>, response: Response<EmployeeResponse>) {

                if(!response.isSuccessful){
                    Toast.makeText(
                        this@MainActivity,
                        "HTTP ${response.code()}",
                        Toast.LENGTH_SHORT
                    ).show()

                    return

                }
                val body = response.body()
                val employees = body?.data.orEmpty() // kalau ksoosng maka employee disi empty array

                // jika employee kosong
                if(employees.isEmpty()){
                    Toast.makeText(
                        this@MainActivity,
                        "Data Employee Kosong",
                        Toast.LENGTH_SHORT
                    ).show()

                    return
                }

                // jika sudah lolos semua validasi
                // ambil data namnya saja
                val names = employees.map { it.name }
                val listAdapter = ArrayAdapter(
                    this@MainActivity,
                    android.R.layout.simple_list_item_1,
                    names
                )

                // set lv_employees adapter agar data tampil
                binding.lvEmployee.adapter= listAdapter

                binding.lvEmployee.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
                    val id = employees[position].id
                    val intent = Intent(this@MainActivity, DetailEmployeeActivity::class.java)
                    intent.putExtra("EXTRA_ID", id)
                    startActivity(intent)
                }



            }

            override fun onFailure(p0: Call<EmployeeResponse?>, p1: Throwable) {
                Toast.makeText(
                    this@MainActivity,
                    "Error",
                    Toast.LENGTH_SHORT
                ).show()
            }

        })
    }

}