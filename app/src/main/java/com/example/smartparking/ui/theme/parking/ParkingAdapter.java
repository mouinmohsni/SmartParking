package com.example.smartparking.ui.theme.parking;



import com.example.smartparking.data.model.Parking;


class ParkingAdapter(
        private val list:List<Parking>
):RecyclerView.Adapter<ParkingAdapter.VH>(){

class VH(v:View):RecyclerView.ViewHolder(v){
        val name=v.findViewById<TextView>(R.id.name)
        val places=v.findViewById<TextView>(R.id.places)
        }

        override fun onCreateViewHolder(
        parent:ViewGroup,
        viewType:Int
        ):VH{

        return VH(
        LayoutInflater.from(parent.context)
        .inflate(
        R.layout.item_parking,
        parent,
        false
        )
        )
        }

        override fun getItemCount()=list.size

        override fun onBindViewHolder(
        holder:VH,
        position:Int
        ){
        val p=list[position]
        holder.name.text=p.name
        holder.places.text=
        "${p.places} places disponibles"
        }
        }
