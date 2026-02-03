package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager

import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.recysler.resy
import com.example.myapplication.story.listGen


class HomeFragment : Fragment() {

    private val list = listGen

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        fun totol(){
            val total = list.filter { it.isAdd }.sumOf { it.price * it.count }
            Toast.makeText(requireContext(), "$total", Toast.LENGTH_SHORT).show()
        }
        val adapter = resy(list) {totol()}
        val recy = view.findViewById<RecyclerView>(R.id.recy)


        recy.adapter = adapter//
        recy.layoutManager = LinearLayoutManager(requireContext())

        return view
    }


}























































//        val resy = view.findViewById<RecyclerView>(R.id.recy)
//        val adapter = recy(datea)
//        resy.adapter = adapter
//        resy.layoutManager = LinearLayoutManager(requireContext())