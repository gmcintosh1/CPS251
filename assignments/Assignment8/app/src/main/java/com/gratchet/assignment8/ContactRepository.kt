package com.gratchet.assignment8

import kotlinx.coroutines.flow.Flow

class ContactRepository(private val contactDao: ContactDao) {
    fun getContactsSortedByNameAsc(): Flow<List<Contact>> {
        return contactDao.getContactsSortedByNameAsc()
    }

    fun getContactsSortedByNameDesc(): Flow<List<Contact>> {
        return contactDao.getContactsSortedByNameDesc()
    }

    fun findContacts(searchQuery: String): Flow<List<Contact>> {
        return contactDao.findContacts(searchQuery)
    }

    suspend fun insert(contact: Contact) {
        contactDao.insert(contact)
    }

    suspend fun delete(contact: Contact) {
        contactDao.delete(contact)
    }
}