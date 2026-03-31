package com.gratchet.assignment8

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ContactDao {
    // Explain the purpose of a Data Access Object (DAO) in this type of application. What specific
    // operations would you expect a Contact DAO to perform?
    @Insert
    suspend fun insert(contact: Contact)

    @Delete
    suspend fun delete(contact: Contact)

    @Query("SELECT * FROM contact_table WHERE name LIKE :searchQuery")
    fun findContacts(searchQuery: String): Flow<List<Contact>>

    @Query("SELECT * FROM contact_table ORDER BY name DESC")
    fun getContactsSortedByNameDesc(): Flow<List<Contact>>

    @Query("SELECT * FROM contact_table ORDER BY name ASC")
    fun getContactsSortedByNameAsc(): Flow<List<Contact>>
}