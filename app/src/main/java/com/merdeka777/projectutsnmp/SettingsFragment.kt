package com.merdeka777.projectutsnmp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.merdeka777.projectutsnmp.databinding.FragmentSettingsBinding
import org.json.JSONObject

class SettingsFragment : Fragment() {
    private lateinit var binding: FragmentSettingsBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Fitur Night Mode [cite: 86]
        binding.switchNightMode.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                // Mengaktifkan mode gelap [cite: 86]
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                // Mengembalikan ke mode terang [cite: 86]
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }

        // Fitur Reset Friends (Menghapus isi tabel my_friends) [cite: 87]
        binding.btnResetFriends.setOnClickListener {
            resetFriends()
        }
    }

    private fun resetFriends() {
        val q = Volley.newRequestQueue(context)
        // Web service terpisah untuk menghapus data
        val url = "https://192.168.1.11/nmp_uas/reset_friends.php"

        val stringRequest = StringRequest(Request.Method.POST, url,
            { response ->
                try {
                    val obj = JSONObject(response)
                    if (obj.getString("result") == "success") {
                        Toast.makeText(context, "All friends have been reset", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(context, "Error parsing response", Toast.LENGTH_SHORT).show()
                }
            },
            {
                Toast.makeText(context, "Connection Error", Toast.LENGTH_SHORT).show()
            }
        )
        q.add(stringRequest)
    }
}