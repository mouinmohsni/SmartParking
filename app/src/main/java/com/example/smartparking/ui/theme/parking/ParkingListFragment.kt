package com.example.smartparking.ui.theme.parking

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.*
import com.example.smartparking.R
import com.example.smartparking.adapters.ParkingAdapter

import com.example.smartparking.viewmodel.ParkingViewModel

class ParkingListFragment : Fragment() {

    private val viewModel:
            ParkingViewModel by viewModels()

    private lateinit var adapter: ParkingAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(
            R.layout.fragment_parking_list,
            container,
            false
        )

        val recycler =
            view.findViewById<RecyclerView>(R.id.recycler)

        recycler.layoutManager =
            LinearLayoutManager(requireContext())

        adapter = ParkingAdapter(emptyList())

        recycler.adapter = adapter

        observeData()

        viewModel.loadParkings()

        return view
    }

    private fun observeData() {

        viewModel.parkingState.observe(viewLifecycleOwner) {

            when(it) {

                is UiState.Loading -> {

                }

                is UiState.Success -> {

                    adapter.updateData(it.data)
                }

                is UiState.Error -> {

                }

                else -> {}
            }
        }
    }
}