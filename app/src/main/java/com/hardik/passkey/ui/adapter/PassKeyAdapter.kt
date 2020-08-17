package com.hardik.passkey.ui.adapter

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.navigation.Navigation
import androidx.recyclerview.widget.RecyclerView
import com.hardik.passkey.R
import com.hardik.passkey.databinding.ItemPasskeyBinding
import com.hardik.passkey.model.Utils
import com.hardik.passkey.ui.fragment.HomeFragmentDirections
import com.hardik.repository.database.model.PassKey

private const val TAG = "PassKeyAdapter"

class PassKeyAdapter(private val context: Context) : RecyclerView.Adapter<PassKeyAdapter.PassKeyViewHolder>() {

    private var mPassKeyList: ArrayList<PassKey> = ArrayList()


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PassKeyViewHolder {
        val binding = ItemPasskeyBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PassKeyViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PassKeyViewHolder, position: Int) {
        val passKey: PassKey = mPassKeyList[position]


        holder.binding.apply {
            txtTitle.text = passKey.title
            imgPasskeyCategory.setImageResource(getImage(passKey.title))
            txtUsername.text = context.getString(R.string.user_name).plus(passKey.username)
            edtxtPassword.setText(passKey.password)

            root.setOnClickListener {
                val action = HomeFragmentDirections.actionHomeFragmentToViewPassKeyFragment(passKey)
                Navigation.findNavController(it).navigate(action)
            }
        }
    }


    override fun getItemCount(): Int {
        Log.d(TAG, "Adapter size : ${mPassKeyList.size}")
        return mPassKeyList.size
    }


    fun setPassKeys(passkeys: List<PassKey>) {
        mPassKeyList = passkeys as ArrayList<PassKey>
        Log.d(TAG, "set PassKeys : ${mPassKeyList.size}")
        notifyDataSetChanged()
    }

    class PassKeyViewHolder(var binding: ItemPasskeyBinding) : RecyclerView.ViewHolder(binding.root)

    private fun getImage(title: String): Int {
        val portal = Utils.getPortals().find { title.contains(it.title, true) }

        return portal?.icon ?: R.mipmap.ic_password
    }
}