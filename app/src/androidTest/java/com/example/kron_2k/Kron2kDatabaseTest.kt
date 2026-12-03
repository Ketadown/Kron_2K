package com.example.kron_2k

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.kron_2k.data.AppDao
import com.example.kron_2k.data.Kron2kDataBase
import com.example.kron_2k.data.User
import org.junit.Assert.assertEquals
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Test
import org.junit.runner.RunWith



@RunWith(AndroidJUnit4::class)
class Kron2kDatabaseTest {
    private fun testDb(block: suspend (AppDao) -> Unit) = runBlocking {
        val db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            Kron2kDataBase::class.java
        ).allowMainThreadQueries().build()
        try {
            block(db.appDao())
        } finally {
            db.close()
        }
    }

    @Test
    fun inserer() = testDb { dao->
        dao.insertUser(User(pseudonyme = "Keta"))

        val users = dao.getAllUser().first()
        assertEquals(1,users.size)
        assertEquals("Keta", users.first().pseudonyme)

    }
}





