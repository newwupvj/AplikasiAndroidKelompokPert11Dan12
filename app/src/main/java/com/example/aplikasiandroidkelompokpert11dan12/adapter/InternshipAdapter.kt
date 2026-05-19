package com.example.aplikasiandroidkelompokpert11dan12.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.aplikasiandroidkelompokpert11dan12.R
import com.example.aplikasiandroidkelompokpert11dan12.model.Internship

class InternshipAdapter(
    private var internships: List<Internship>,
    private var viewMode: Int,
    private val onItemClick: (Internship) -> Unit,
    private val onApplyClick: (Internship) -> Unit
) : RecyclerView.Adapter<InternshipAdapter.InternshipViewHolder>() {

    companion object {
        const val MODE_LIST = 1
        const val MODE_GRID = 2
        const val MODE_CARD = 3
    }

    class InternshipViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivCompanyLogo: ImageView = itemView.findViewById(R.id.ivCompanyLogo)
        val tvPosition: TextView = itemView.findViewById(R.id.tvPosition)
        val tvCompanyName: TextView = itemView.findViewById(R.id.tvCompanyName)
        val tvLocation: TextView? = itemView.findViewById(R.id.tvLocation)
        val tvDescription: TextView? = itemView.findViewById(R.id.tvDescription)
        val btnApply: View? = itemView.findViewById(R.id.btnApply)
    }

    override fun getItemViewType(position: Int): Int {
        return viewMode
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InternshipViewHolder {
        val layoutId = when (viewType) {
            MODE_LIST -> R.layout.item_internship_list
            MODE_GRID -> R.layout.item_internship_grid
            MODE_CARD -> R.layout.item_internship_card
            else -> R.layout.item_internship_list
        }
        val view = LayoutInflater.from(parent.context).inflate(layoutId, parent, false)
        return InternshipViewHolder(view)
    }

    override fun onBindViewHolder(holder: InternshipViewHolder, position: Int) {
        val internship = internships[position]
        holder.ivCompanyLogo.setImageResource(internship.imageResId)
        holder.tvPosition.text = internship.position
        holder.tvCompanyName.text = internship.companyName
        holder.tvLocation?.text = internship.location
        holder.tvDescription?.text = internship.description

        holder.itemView.setOnClickListener { onItemClick(internship) }
        holder.btnApply?.setOnClickListener { onApplyClick(internship) }
    }

    override fun getItemCount(): Int = internships.size

    fun updateViewMode(newMode: Int) {
        viewMode = newMode
        notifyDataSetChanged()
    }

    fun updateData(newData: List<Internship>) {
        internships = newData
        notifyDataSetChanged()
    }
}
