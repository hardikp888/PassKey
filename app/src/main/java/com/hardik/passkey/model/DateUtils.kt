package com.hardik.passkey.model

import java.text.SimpleDateFormat
import java.util.*

private const val DATE_FORMAT = "dd/M/yyyy hh:mm:ss"

object DateUtils {

    fun getToday(): String {
        val sdf = SimpleDateFormat(DATE_FORMAT, Locale.getDefault())
        return sdf.format(Date())
    }
}