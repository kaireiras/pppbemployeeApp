package com.example.employeeapp.network

import com.example.employeeapp.model.EmployeeDetailResponse
import com.example.employeeapp.model.EmployeeResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    // digunakana karena kita mau call api dengan url = BASE_URL+ "/employees"
    @GET("employees")
    fun getAllEmployee(): Call<EmployeeResponse>


    // handle cal api untuk detail employee
    // url = base_url + "/employees/{id}"
    @GET("employees/{id}")
    fun getEmployeeById(
        @Path("id") id: Int
    ): Call<EmployeeDetailResponse>

}