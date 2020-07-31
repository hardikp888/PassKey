package com.hardik.passkey.ui.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.hardik.passkey.R
import com.hardik.passkey.databinding.ItemTutorialPageBinding

class TutorialPagerAdapter(private val context: Context) : RecyclerView.Adapter<TutorialViewHolder>() {

    private val colors = intArrayOf(R.color.bg_screen1, R.color.bg_screen2,
            R.color.bg_screen3, R.color.bg_screen4)

    private val icons = intArrayOf(R.drawable.ic_password, R.drawable.ic_storage,
            R.drawable.ic_easy, R.drawable.ic_security)

    private val titles = intArrayOf(R.string.slide_1_title, R.string.slide_2_title,
            R.string.slide_3_title, R.string.slide_4_title)

    private val descriptions = intArrayOf(R.string.slide_1_desc, R.string.slide_2_desc,
            R.string.slide_3_desc, R.string.slide_4_desc)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TutorialViewHolder {
        val binding = ItemTutorialPageBinding.inflate(LayoutInflater.from(parent.context),
                parent, false)
        return TutorialViewHolder(binding)

    }

    override fun getItemCount(): Int {
        return colors.size
    }

    override fun onBindViewHolder(holder: TutorialViewHolder, position: Int) {
        holder.binding.txtTutorialTitle.text = context.getString(titles[position])
        holder.binding.txtTutorialDescription.text = context.getString(descriptions[position])
        holder.binding.imgTutorial.setImageDrawable(ContextCompat.getDrawable(context, icons[position]));
        holder.binding.layoutTutorial.setBackgroundColor(ContextCompat.getColor(context, colors[position]))
    }
}

class TutorialViewHolder(var binding: ItemTutorialPageBinding) : RecyclerView.ViewHolder(binding.root)