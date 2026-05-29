package com.example.smartparking.ui.theme.reservation

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.*
import com.example.smartparking.R
import com.example.smartparking.adapters.ReservationAdapter
import com.example.smartparking.viewmodel.ReservationViewModel

class MyReservationsFragment : Fragment() {

    private val viewModel:
            ReservationViewModel by viewModels()

    private lateinit var adapter:
            ReservationAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(
            R.layout.fragment_my_reservations,
            container,
            false
        )

        val recycler =
            view.findViewById<RecyclerView>(R.id.recycler)

        recycler.layoutManager =
            LinearLayoutManager(requireContext())

        adapter = ReservationAdapter(emptyList())

        recycler.adapter = adapter

        viewModel.myReservations.observe(
            viewLifecycleOwner
        ) {

            adapter.updateData(it)
        }

        viewModel.loadReservations()

        return view
    }
}