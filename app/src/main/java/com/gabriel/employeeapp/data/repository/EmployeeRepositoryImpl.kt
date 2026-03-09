package com.gabriel.employeeapp.data.repository

import android.app.Application
import com.gabriel.employeeapp.data.model.Person
import com.gabriel.employeeapp.data.remote.PersonApi

class PersonRepository constructor(
    private val api: PersonApi,
    private val appContext: Application
){
    suspend fun getAll(): List<Person> = api.getPeople()

    suspend fun getById(id: Int): Person = api.getPerson(id)

    suspend fun create(person: Person): Person = api.createPerson(person)

    suspend fun update(id: Int, person: Person): Person = api.updatePerson(id, person)

    suspend fun delete(id: Int) = api.deletePerson(id)
}