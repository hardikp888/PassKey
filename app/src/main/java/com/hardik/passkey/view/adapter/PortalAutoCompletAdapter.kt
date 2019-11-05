package com.hardik.passkey.view.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Filter
import android.widget.ImageView
import android.widget.TextView
import com.hardik.passkey.R
import com.hardik.passkey.model.Portal

class PortalAutoCompletAdapter(context: Context?, list: ArrayList<Portal>) : ArrayAdapter<Portal>(context, 0, list) {

    var mPortalList: ArrayList<Portal>? = null

    init {
        mPortalList = list
    }

    override fun getCount(): Int {
        return mPortalList?.size!!
    }

    override fun getFilter(): Filter {
        return PortalFilter(this, mPortalList)
    }

    @SuppressLint("ViewHolder")
    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {

        val portal: Portal = mPortalList?.get(position) ?: Portal(0, "", 0)

        var view: View = LayoutInflater.from(parent?.context).inflate(R.layout.adapter_portal, parent, false)

        val imgPortal: ImageView = view.findViewById(R.id.img_portal)
        val txtPortal: TextView = view.findViewById(R.id.txt_portal)

        imgPortal.setImageResource(portal.icon)
        imgPortal.setTag(R.id.img_portal, portal.icon)
        txtPortal.text = portal.title

        return view
    }

    public fun updateData(newList: ArrayList<Portal>) {
        mPortalList?.clear()
        mPortalList?.addAll(newList)
        notifyDataSetChanged()
    }
}