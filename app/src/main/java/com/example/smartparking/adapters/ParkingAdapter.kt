package com.example.smartparking.adapters

import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.example.smartparking.R
import com.example.smartparking.data.model.Parking

class ParkingAdapter(
    private var list: List<Parking>
) : RecyclerView.Adapter<ParkingAdapter.ViewHolder>() {

    inner class ViewHolder(view: View)
        : RecyclerView.ViewHolder(view) {

        val name = view.findViewById<TextView>(R.id.name)

        val location =
            view.findViewById<TextView>(R.id.location)

        val places =
            view.findViewById<TextView>(R.id.places)

        val reserveBtn =
            view.findViewById<Button>(R.id.reserveBtn)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater
            .from(parent.context)
            .inflate(
                R.layout.item_parking,
                parent,
                false
            )

        return ViewHolder(view)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val parking = list[position]

        holder.name.text = parking.name

        holder.location.text = parking.location
        holder.reserveBtn.setOnClickListener {

        }

        holder.places.text =
            "${parking.availablePlaces} places disponibles"
    }

    fun updateData(newList: List<Parking>) {
        list = newList
        notifyDataSetChanged()
    }
}