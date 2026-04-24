package com.example.kardashin_02

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.Spinner
import com.google.android.material.snackbar.Snackbar

class CalculateFragment : Fragment() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    @SuppressLint("ResourceType")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        var view = inflater.inflate(R.layout.fragment_calculate, container, false)

        var btn = view.findViewById<Button>(R.id.btn)
        var btn2 = view.findViewById<Button>(R.id.btn2)

        var spinner = view.findViewById<Spinner>(R.id.spinner)

        var adapter = ArrayAdapter(
            requireContext(),
            androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
            R.array.comn
        )

        spinner.adapter = adapter

        btn2.setOnClickListener() {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, CalculateFragment())
                .addToBackStack(null)
                .commit()
        }

        return view
    }
}