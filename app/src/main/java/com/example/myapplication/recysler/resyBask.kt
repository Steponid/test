package com.example.myapplication.recysler

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.activity.R
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.general

class resyBask(private  val list: MutableList<general>) : RecyclerView.Adapter<resyBask.VHRY>() {

    private var Showlist = list.filter { it.isAdd == true }.toMutableList()

    private fun filter(){
        Showlist = list.filter { it.isAdd == true }.toMutableList()
        notifyDataSetChanged()
    }

    class VHRY(view: View): RecyclerView.ViewHolder(view) {
        val title = view.findViewById<TextView>(com.example.myapplication.R.id.title_item)
        val category = view.findViewById<TextView>(com.example.myapplication.R.id.catigory_item)
        val price = view.findViewById<TextView>(com.example.myapplication.R.id.price_item)
        val button = view.findViewById<Button>(com.example.myapplication.R.id.button_item)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VHRY {
        val view = LayoutInflater.from(parent.context).inflate(com.example.myapplication.R.layout.item, parent, false)
        return VHRY(view)
    }

    override fun onBindViewHolder(holder: VHRY, position: Int) {
        val item = Showlist[position]

        holder.title.text = item.title
        holder.category.text = item.category
        holder.price.text = item.price.toString()

        if (item.isAdd){
            holder.button.text = "ddd"
        }else{
            holder.button.text = "bbb"

        }

        holder.button.setOnClickListener {
            item.isAdd = !item.isAdd

            filter()
        }

    }

    override fun getItemCount(): Int = Showlist.size
}