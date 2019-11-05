package com.hardik.passkey

import android.os.Bundle
import android.text.TextUtils
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.hardik.repository.firebase.FirebaseManager
import kotlinx.android.synthetic.main.activity_feature_request.*

class FeatureRequestActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_feature_request)

        val toolbar = findViewById<Toolbar>(R.id.toolbar_feature_request)
        toolbar.title = "Feature Request"
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        fab_send_feature.setOnClickListener {

            val requestedFeature: String = edtxt_feature_request.text.toString()

            if (TextUtils.isEmpty(requestedFeature)) {
                Toast.makeText(this@FeatureRequestActivity, "Please add feature description that you want in this application", Toast.LENGTH_LONG).show()
            } else {
                FirebaseManager().sendFeatureRequest(requestedFeature)
                finish()
            }
        }
    }

    override fun onOptionsItemSelected(item: MenuItem?): Boolean {
        if (item?.itemId == android.R.id.home) {
            onBackPressed()
        }
        return true
    }
}
