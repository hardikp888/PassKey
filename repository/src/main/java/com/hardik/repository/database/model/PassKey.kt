package com.hardik.repository.database.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.*


@Entity(tableName = "passkey")
class PassKey {

    @PrimaryKey(autoGenerate = true)
    var id: Int = 0

    var title: String? = null

    var username: String? = null

    var password: String? = null

    var confirmPassword: String? = null

    var image: Int = 0

    var time: String? = null
}