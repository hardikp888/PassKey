package com.hardik.repository.database.model

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "passkey")
data class PassKey(

        @PrimaryKey(autoGenerate = true)
        var id: Int = 0,

        var title: String,

        var username: String = "",

        var password: String,

        var confirmPassword: String,

        var image: Int = 0,

        var time: String
)