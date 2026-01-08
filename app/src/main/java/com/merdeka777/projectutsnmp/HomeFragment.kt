package com.merdeka777.projectutsnmp

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.merdeka777.projectutsnmp.databinding.FragmentHomeBinding
import org.json.JSONObject

class HomeFragment : Fragment() {
    private lateinit var binding: FragmentHomeBinding
    private var mahasiswaList = ArrayList<Mahasiswa>()
    private lateinit var adapter: MahasiswaAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = MahasiswaAdapter(mahasiswaList)
        binding.recMahasiswa.layoutManager = LinearLayoutManager(context)
        binding.recMahasiswa.adapter = adapter

        // Ambil data dari server
        fetchData()
    }

    private fun fetchData() {
        val q = Volley.newRequestQueue(context)
        val url = "http://192.168.1.11/nmp_uas/get_all_student.php"

        val stringRequest = StringRequest(Request.Method.POST, url,
            { response ->
                try {
                    val obj = JSONObject(response)
                    if (obj.getString("result") == "success") {
                        val data = obj.getJSONArray("data")
                        mahasiswaList.clear()

                        for (i in 0 until data.length()) {
                            val s = data.getJSONObject(i)
                            val m = Mahasiswa(
                                s.getString("nama"),
                                s.getString("nrp"),
                                s.getString("program"),
                                s.getString("photo_url"), // Nama file di drawable
                                s.getString("about_me"),
                                s.getString("my_course"),
                                s.getString("my_experience"),
                                false,
                                s.getString("email")
                            )
                            mahasiswaList.add(m)
                        }
                        adapter.notifyDataSetChanged()
                    }
                } catch (e: Exception) {
                    Log.e("JSON_ERROR", "Parsing error: ${e.message}")
                }
            },
            { error ->
                Log.e("VOLLEY_ERROR", "Connection error: ${error.message}")
            }
        )
        q.add(stringRequest)
    }
}