package com.hardik.passkey.view

import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.ViewModelProviders
import com.google.android.material.snackbar.Snackbar
import com.hardik.passkey.R
import com.hardik.passkey.model.Utils
import com.hardik.passkey.view.adapter.PortalAutoCompletAdapter
import com.hardik.passkey.viewmodel.AddEditPassKeyViewModel
import com.hardik.repository.database.model.PassKey
import kotlinx.android.synthetic.main.activity_add_edit_pass_key.*
import java.text.SimpleDateFormat
import java.util.*


class AddEditPassKeyActivity : AppCompatActivity() {

    private var mViewMode: AddEditPassKeyViewModel? = null
    private var mPassKey: PassKey? = null

    companion object {
        public const val PASSKEY_ID: String = "passKeyID"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_pass_key)
        mViewMode = ViewModelProviders.of(this).get(AddEditPassKeyViewModel::class.java)

        initUI()
    }

    private fun initUI() {

        //Setup toolbar
        val toolbar = findViewById<Toolbar>(R.id.toolbar_add_edit_passkey)
        toolbar.title = ""
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        fab_save.setOnClickListener { view -> onSaveClick(view) }
        fab_delete.setOnClickListener { onDeleteClick(mPassKey) }
        fab_edit.setOnClickListener { onEditClick(mPassKey) }

        val adapter = PortalAutoCompletAdapter(this, Utils().getPortals())
        edtxt_title.run {
            setAdapter(adapter)
            onItemClickListener = AdapterView.OnItemClickListener { _, view, _, _ ->
                onPortalListClick(view = view)
            }
        }

        mPassKey = getPassKey()

        if (mPassKey == null) {
            mViewMode?.setPassKeyMode(AddEditPassKeyViewModel.PASSKEY_MODE_ADD)
            handleAddPassKeyView()
        } else {
            mViewMode?.setPassKeyMode(AddEditPassKeyViewModel.PASSKEY_MODE_VIEW)
            handleViewPassKeyView(mPassKey!!)
        }
    }

    private fun handleViewPassKeyView(passKey: PassKey) {
        input_layout_confirm_password.visibility = View.GONE
        input_layout_title.isEnabled = false
        edtxt_title.setText(passKey.title)
        edtxt_username.setText(passKey.username)
        edtxt_username.isEnabled = false
        edtxt_password.setText(passKey.password)
        edtxt_password.isEnabled = false
        fab_delete.visibility = View.VISIBLE
        fab_save.visibility = View.GONE
        fab_edit.visibility = View.VISIBLE

        passKey.image = Utils().loadPortals()[passKey.title?.trim()?.toLowerCase()]
                ?: R.drawable.ic_key
        img_category.setImageResource(passKey.image)

    }

    private fun onDeleteClick(passKey: PassKey?) {
        if (passKey != null) {
            mViewMode?.deletePassKey(passKey)
            finish()
        }
    }

    private fun onSaveClick(view: View) {

        val passkey = PassKey()
        passkey.title = edtxt_title!!.text.toString()
        passkey.username = edtxt_username.text.toString()
        passkey.password = edtxt_password!!.text.toString()
        passkey.confirmPassword = edtxt_confirm_password!!.text.toString()

        val sdf = SimpleDateFormat("dd/M/yyyy hh:mm:ss")
        val currentDate = sdf.format(Date())
        passkey.time = currentDate

        passkey.image = Utils().loadPortals()[edtxt_title?.text.toString()]
                ?: R.drawable.ic_key


        if (mViewMode!!.validateData(passkey)) {
            if (mViewMode?.getPassKeyMode() == AddEditPassKeyViewModel.PASSKEY_MODE_ADD) {
                mViewMode?.savePassKey(passkey)
            } else {
                passkey.id = mPassKey?.id!!
                mViewMode?.updatePassKey(passkey)
            }
            finish()
        } else {
            Snackbar.make(view, "You have inserted invalid values", Snackbar.LENGTH_LONG).show()
        }


    }

    private fun onEditClick(passKey: PassKey?) {
        input_layout_title?.isEnabled = true
        edtxt_title?.setText(passKey?.title)

        edtxt_username.setText(passKey?.username)
        edtxt_username.isEnabled = true

        edtxt_password?.setText(passKey?.password)
        edtxt_password?.isEnabled = true

        input_layout_confirm_password.visibility = View.VISIBLE
        edtxt_confirm_password?.setText(passKey?.password)

        img_category?.setImageResource(passKey?.image!!)


        fab_delete?.visibility = View.GONE

        fab_save.visibility = View.VISIBLE
        fab_edit?.visibility = View.GONE

        mViewMode?.setPassKeyMode(AddEditPassKeyViewModel.PASSKEY_MODE_EDIT)
    }

    private fun handleAddPassKeyView() {
        edtxt_confirm_password?.visibility = View.VISIBLE
    }

    private fun getPassKey(): PassKey? {
        val id: Int? = intent?.extras?.getInt(PASSKEY_ID)

        if (id != null && id > 0) {
            return mViewMode?.getPassKey(id)
        }
        return null
    }

    override fun onOptionsItemSelected(item: MenuItem?): Boolean {
        if (item?.itemId == android.R.id.home) {
            onBackPressed()
        }
        return super.onOptionsItemSelected(item)
    }


    private fun onPortalListClick(view: View) {
        edtxt_title?.setText(view.findViewById<TextView>(R.id.txt_portal).text)

        val image: Int = Utils().loadPortals()[edtxt_title?.text.toString()]
                ?: R.drawable.ic_key
        img_category?.setImageResource(image)
    }
}
