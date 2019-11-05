package com.hardik.passkey.view

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.view.View.GONE
import android.view.View.VISIBLE
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.get
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProviders
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView.VERTICAL
import com.hardik.passkey.FeatureRequestActivity
import com.hardik.passkey.R
import com.hardik.passkey.view.adapter.PassKeyAdapter
import com.hardik.passkey.viewmodel.HomeViewModel
import com.hardik.repository.database.model.PassKey
import kotlinx.android.synthetic.main.activity_home.*


class HomeActivity : AppCompatActivity() {

    private var mAdapter: PassKeyAdapter? = null
    private var mViewModel: HomeViewModel? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)
        mViewModel = ViewModelProviders.of(this).get(HomeViewModel::class.java)

        initUI()
    }

    private fun initUI() {

        //Set toolbar
        val toolbar = findViewById<Toolbar>(R.id.toolbar_home)
        toolbar.setTitle(R.string.app_name)
        setSupportActionBar(toolbar)


        //Set passkey recycler view
        val itemDecor = androidx.recyclerview.widget.DividerItemDecoration(this, VERTICAL)
        mAdapter = PassKeyAdapter(this)
        list_passkey.run {
            adapter = mAdapter
            layoutManager = LinearLayoutManager(this@HomeActivity)
            addItemDecoration(itemDecor)
        }
        mViewModel?.getAllPassKeys()?.observe(this, passKeyObserver)


        //Add password click listener
        fab_add.setOnClickListener {
            startActivity(Intent(this, AddEditPassKeyActivity::class.java))
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_home, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem?): Boolean {

        when (item?.itemId) {
            R.id.menu_rate -> launchPlayStore()
            R.id.menu_feature_request -> launchFeatureRequest()
            else -> Log.d("Home", "Invalid request")
        }
        return true
    }

    private val passKeyObserver: Observer<List<PassKey>> = Observer { passKey: List<PassKey>? ->
        passKey?.let {

            mAdapter?.setPassKeys(passKey)

            if (mAdapter?.itemCount == 0) {
                list_passkey.visibility = GONE
                emptyView?.visibility = VISIBLE
            } else {
                list_passkey.visibility = VISIBLE
                emptyView?.visibility = GONE
            }

        }
    }

    private fun launchPlayStore() {
        Toast.makeText(this@HomeActivity, "Provide you valuable rating", Toast.LENGTH_LONG).show()

        val appPackageName = packageName // package name of the app
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$appPackageName")))
        } catch (anfe: android.content.ActivityNotFoundException) {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=$appPackageName")))
        }
    }

    private fun launchFeatureRequest() {
        startActivity(Intent(this@HomeActivity, FeatureRequestActivity::class.java))
    }

}
