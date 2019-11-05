package com.hardik.passkey.view.adapter

import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.hardik.passkey.R
import com.hardik.passkey.model.Utils
import com.hardik.passkey.view.AddEditPassKeyActivity
import com.hardik.repository.database.model.PassKey
import kotlinx.android.synthetic.main.activity_add_edit_pass_key.*

class PassKeyAdapter(context: Context) : RecyclerView.Adapter<PassKeyAdapter.PassKeyViewHolder>() {

    private val tag: String? = PassKeyAdapter::class.toString()
    private val mContext = context

    private var mPassKeyList: ArrayList<PassKey> = ArrayList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PassKeyViewHolder {
        val view: View = LayoutInflater.from(parent.context).inflate(R.layout.item_passkey, parent, false)
        return PassKeyViewHolder(view)
    }

    override fun onBindViewHolder(holder: PassKeyViewHolder, position: Int) {
        val passKey: PassKey = mPassKeyList[position]
        holder.mTxtTitle?.text = passKey.title

        passKey.image = Utils().loadPortals()[passKey.title?.trim()?.toLowerCase()]
                ?: R.drawable.ic_key
        holder.mImgCategory?.setImageResource(passKey.image)


        holder.mRootView.setOnClickListener {
            val viewIntent = Intent(mContext, AddEditPassKeyActivity::class.java)
            viewIntent.putExtra(AddEditPassKeyActivity.PASSKEY_ID, passKey.id)
            mContext.startActivity(viewIntent)
        }
    }


    override fun getItemCount(): Int {
        Log.d(tag, "Adapter size : ${mPassKeyList.size}")
        return mPassKeyList.size
    }


    fun setPassKeys(passkeys: List<PassKey>) {
        mPassKeyList = passkeys as ArrayList<PassKey>
        Log.d(tag, "set PassKeys : ${mPassKeyList.size}")
        notifyDataSetChanged()
    }

    class PassKeyViewHolder(viewItem: View) : RecyclerView.ViewHolder(viewItem) {

        var mTxtTitle: TextView? = null
        var mImgCategory: ImageView? = null
        var mRootView: View = viewItem

        init {
            mTxtTitle = viewItem.findViewById(R.id.txt_title)
            mImgCategory = viewItem.findViewById(R.id.img_passkey_category)
        }
    }
}