package com.hardik.passkey.view.adapter

import android.widget.Filter
import com.hardik.passkey.model.Portal
import com.hardik.passkey.model.Utils

class PortalFilter(adapter: PortalAutoCompletAdapter, portalList: ArrayList<Portal>?) : Filter() {

    private val mAdapter: PortalAutoCompletAdapter = adapter
    private val mPortalList: ArrayList<Portal>? = Utils().getPortals()
    private var mFilteredList: ArrayList<Portal> = ArrayList()


    override fun publishResults(constraint: CharSequence?, results: FilterResults?) {
        mAdapter.updateData(results?.values as ArrayList<Portal>)
    }

    override fun performFiltering(constraint: CharSequence?): FilterResults {

        val filterResult = FilterResults()

        //Cleat existing search
        mFilteredList.clear()


        if (constraint.isNullOrBlank()) {
            mFilteredList.addAll(mPortalList!!)
        } else {
            val input: String = constraint.toString().trim().toLowerCase()

            for (portal in mPortalList!!) {
                if (portal.title.trim().toLowerCase().contains(input, true)) {
                    mFilteredList.add(portal)
                }
            }
        }

        filterResult.values = mFilteredList
        filterResult.count = mFilteredList.size

        return filterResult
    }
}