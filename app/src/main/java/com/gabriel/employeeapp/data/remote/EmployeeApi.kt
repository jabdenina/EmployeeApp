package com.gabriel.employeeapp.data.remote

import com.gabriel.employeeapp.data.model.Person
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface PersonApi {
    @GET("/api/employee")
    suspend fun getPeople(): List<Person>

    @GET("/api/employee/{id}")
    suspend fun getPerson(@Path("id") id: Int): Person

    @POST("/api/employee")
    suspend fun createPerson(@Body person: Person): Person

    @PUT("/api/employee/{id}")
    suspend fun updatePerson(@Path("id") id: Int, @Body person: Person): Person

    @DELETE("/api/employee/{id}")
    suspend fun deletePerson(@Path("id") id: Int)
}