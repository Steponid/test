package com.example.myapplication.recysler

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.general
import com.google.android.material.bottomsheet.BottomSheetDialog

class resy(private val List: MutableList<general>, private val ceelback: ()-> Unit = {}) : RecyclerView.Adapter<resy.VH>() {

    private var fullList = List

    fun filtr(text: String){
        if (text == null){
            fullList = List
        }else{
            fullList.filter { it.category == text }.toMutableList()
        }
        notifyDataSetChanged()
    }

    class VH(val view: View) : RecyclerView.ViewHolder(view) {
        val title = view.findViewById<TextView>(R.id.title_item)
        val category = view.findViewById<TextView>(R.id.catigory_item)
        val price = view.findViewById<TextView>(R.id.price_item)
        val button = view.findViewById<Button>(R.id.button_item)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = fullList[position]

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
            notifyItemChanged(position)
            ceelback()
        }
        holder.view.setOnClickListener {
            val dialog = BottomSheetDialog(holder.view.context)
            val view = LayoutInflater.from(holder.view.context).inflate(R.layout.buttom_sheet, null, false)

            dialog.setContentView(view)
            dialog.show()
        }
    }

    override fun getItemCount(): Int = fullList.size
}