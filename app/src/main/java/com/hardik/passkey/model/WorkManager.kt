package com.hardik.passkey.model

import java.util.concurrent.Executor
import java.util.concurrent.Executors

class WorkManager {
    private var mDatabaseThread: Executor? = null

    private fun WorkManager(databaseThread: Executor) {
        mDatabaseThread = databaseThread
    }

    constructor() {
        this.WorkManager(Executors.newCachedThreadPool())
    }

    fun getDatabaseThread(): Executor? {
        return mDatabaseThread
    }
}