package com.example.smartparking.adapters

import android.view.*
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.smartparking.R
import com.example.smartparking.data.model.Reservation

class ReservationAdapter(
    private var list: List<Reservation>
) : RecyclerView.Adapter<ReservationAdapter.ViewHolder>() {

    inner class ViewHolder(view: View)
        : RecyclerView.ViewHolder(view) {

        val parkingName =
            view.findViewById<TextView>(R.id.parkingName)

        val date =
            view.findViewById<TextView>(R.id.date)

        val status =
            view.findViewById<TextView>(R.id.status)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_reservation,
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

        val reservation = list[position]

        holder.parkingName.text =
            reservation.parkingName

        holder.date.text =
            reservation.date

        holder.status.text =
            reservation.status
    }

    fun updateData(newList: List<Reservation>) {

        list = newList

        notifyDataSetChanged()
    }
}