package com.hardik.repository

import android.content.Context
import androidx.room.Room
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.runner.AndroidJUnit4
import com.hardik.repository.database.PassKeyDatabase
import com.hardik.repository.database.dao.PassKeyDao
import com.hardik.repository.database.model.PassKey
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.lang.Exception


@RunWith(AndroidJUnit4::class)
class DatabaseTest {

    private lateinit var dao: PassKeyDao
    private lateinit var db: PassKeyDatabase

    @Before
    fun createDb() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        db = Room.inMemoryDatabaseBuilder(context, PassKeyDatabase::class.java).allowMainThreadQueries().build()
        dao = db.getPasskeyDao()
    }

    @After
    fun closeDb() {
        db.close()
    }

    @Test
    @Throws(Exception::class)
    fun insertPassKeyData() {

        val passkey: PassKey = PassKey().apply {
            title = "Gmail"
            username = "Hardik"
            password = "Harry"
            confirmPassword = "Harry"
        }

        val result = dao.addPassKey(passkey)


        val storedPassKey: PassKey? = dao.getPassKeys()[0]

        Assert.assertNotNull(storedPassKey)

        Assert.assertEquals("Harry", storedPassKey?.confirmPassword)
    }
}