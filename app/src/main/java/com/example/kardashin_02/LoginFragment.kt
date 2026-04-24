package com.example.kardashin_02

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import com.google.android.material.snackbar.Snackbar


class LoginFragment : Fragment() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        var view = inflater.inflate(R.layout.fragment_login, container, false)

        var prefs = requireActivity().getSharedPreferences("APP_PREFS", Context.MODE_PRIVATE)

        var login = view.findViewById<EditText>(R.id.login).toString()
        var pass = view.findViewById<EditText>(R.id.password).toString()
        var btn = view.findViewById<Button>(R.id.btn)

        login = prefs.getString("login", "").toString()
        pass = prefs.getString("password", "").toString()

        btn.setOnClickListener() {
            if (pass.isEmpty() && login.isEmpty()) {
                Snackbar.make(view, "Введите логин и пароль", Snackbar.LENGTH_LONG)
                    .show()
            }

            if (pass != prefs.getString("password", "").toString() &&
                login != prefs.getString("login", "").toString()) {
                Snackbar.make(view, "Неверный логин и пароль", Snackbar.LENGTH_LONG)
                    .show()
            }

            prefs.edit()
                .putString("login", login)
                .putString("password", pass)
                .apply()

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, CalculateFragment())
                .addToBackStack(null)
                .commit()
        }

        return view
    }
}