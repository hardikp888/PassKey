package com.hardik.passkey.view

import android.app.Activity
import android.app.KeyguardManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProviders
import com.google.android.material.snackbar.Snackbar
import com.hardik.passkey.R
import com.hardik.passkey.model.PrefManager
import com.hardik.passkey.viewmodel.SplashViewModel


class SplashActivity : AppCompatActivity() {

    var mViewModel: SplashViewModel? = null
    private val LOCK_REQUEST_CODE = 1
    private val SECURITY_SETTING_REQUEST_CODE = 2
    private var prefManager: PrefManager? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        mViewModel = ViewModelProviders.of(this).get(SplashViewModel::class.java)


        // Checking for first time launch - before calling setContentView()
        prefManager = PrefManager(this)
        if (!prefManager!!.isFirstTimeLaunch()) {
            authenticateUser()
        } else {
            startActivity(Intent(this, TutorialActivity::class.java))
            finish()
        }


    }

    private fun authenticateUser() {

        //Get the instance of KeyGuardManager
        val keyguardManager = getSystemService(Context.KEYGUARD_SERVICE) as KeyguardManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP && isDeviceSecure()) {
            val intent = keyguardManager.createConfirmDeviceCredentialIntent("PassKey Authentication", "Authenticate your self to access data")

            try {
                startActivityForResult(intent, LOCK_REQUEST_CODE)

            } catch (e: Exception) {
                Toast.makeText(this, R.string.went_wrong, Snackbar.LENGTH_LONG).show()
                val intent = Intent(Settings.ACTION_SECURITY_SETTINGS)
                try {
                    startActivityForResult(intent, SECURITY_SETTING_REQUEST_CODE)
                } catch (ex: Exception) {
                }
            }
        } else {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        when (requestCode) {
            LOCK_REQUEST_CODE -> if (resultCode == Activity.RESULT_OK) {
                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            }

            SECURITY_SETTING_REQUEST_CODE ->
                //When user is enabled Security settings then we don't get any kind of RESULT_OK
                //So we need to check whether device has enabled screen lock or not
                if (isDeviceSecure()) {
                    //If screen lock enabled show toast and start intent to authenticate user
                    Toast.makeText(this, "Enabled Successfully", Toast.LENGTH_SHORT).show()
                    authenticateUser()
                } else {
                    //If screen lock is not enabled just update text
                }
        }
    }

    /**
     * method to return whether device has screen lock enabled or not
     */
    private fun isDeviceSecure(): Boolean {
        val keyguardManager = getSystemService(Context.KEYGUARD_SERVICE) as KeyguardManager

        //this method only work whose api level is greater than or equal to Jelly_Bean (16)
        return Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN && keyguardManager.isKeyguardSecure
    }

}
