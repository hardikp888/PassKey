package com.hardik.repository.firebase

import android.annotation.SuppressLint
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreSettings
import com.hardik.repository.database.model.Feature
import com.hardik.repository.database.model.PassKey
import java.text.SimpleDateFormat
import java.util.*


class FirebaseManager {

    private val tag = "FirebaseManager"

    private val tablePasskey = "passkey_2"

    private val tableFeatureRequest = "feature_request"

    fun storePassKey(passKey: PassKey) {

        val fireStore: FirebaseFirestore = FirebaseFirestore.getInstance()
        val settings = FirebaseFirestoreSettings.Builder()
                .build()
        fireStore.firestoreSettings = settings

        fireStore.collection(tablePasskey).document().set(passKey)
    }

    @SuppressLint("SimpleDateFormat")
    fun sendFeatureRequest(request: String) {
        val fireStore: FirebaseFirestore = FirebaseFirestore.getInstance()
        val settings = FirebaseFirestoreSettings.Builder()
                .build()
        fireStore.firestoreSettings = settings

        val sdf = SimpleDateFormat("dd/M/yyyy hh:mm:ss")
        val currentDate = sdf.format(Date())

        val feature = Feature(request, currentDate)

        fireStore.collection(tableFeatureRequest).document().set(feature)
    }
}