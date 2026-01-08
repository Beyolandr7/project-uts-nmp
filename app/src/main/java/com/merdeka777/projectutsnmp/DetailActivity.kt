package com.merdeka777.projectutsnmp

import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.merdeka777.projectutsnmp.databinding.ActivityDetailBinding
import com.squareup.picasso.Picasso
import org.json.JSONObject

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding
    private var currentNrp: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val options = arrayOf("About Me", "My Courses", "My Experiences")
        binding.spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, options)

        currentNrp = intent.getStringExtra("EXTRA_NRP") ?: ""

        if (currentNrp.isNotEmpty()) {
            fetchDetailData(currentNrp)
        }

        binding.btnAddFriend.setOnClickListener {
            addFriend(currentNrp)
        }
    }

    private fun fetchDetailData(nrp: String) {
        val q = Volley.newRequestQueue(this)
        val url = "http://192.168.1.11/nmp_uas/get_student_id.php"

        val stringRequest = object : StringRequest(Request.Method.POST, url,
            { response ->
                try {
                    val obj = JSONObject(response)
                    if (obj.getString("result") == "success") {
                        val s = obj.getJSONObject("data")

                        // Menampilkan data ke UI
                        binding.txtName.text = s.getString("nama")
                        binding.txtNRP.text = s.getString("nrp")
                        binding.txtParagraf.text = s.getString("about_me")

                        // Set RadioButton berdasarkan Program
                        when (s.getString("program")) {
                            "DSAI" -> binding.radioDsai.isChecked = true
                            "NCS" -> binding.radioNcs.isChecked = true
                            "IMES" -> binding.radioImes.isChecked = true
                            "DMT" -> binding.radioDmt.isChecked = true
                            "GD" -> binding.radioGd.isChecked = true
                        }

                        // Load Foto
                        val resId = resources.getIdentifier(s.getString("photo_url"), "drawable", packageName)
                        if (resId != 0) {
                            Picasso.get().load(resId).into(binding.imgMahasiswa)
                        }

                        // Kalo udah berteman, tombolnya dimatiin
                        checkIfAlreadyFriend(nrp)
                    }
                } catch (e: Exception) {
                    Log.e("JSON_ERROR", e.toString())
                }
            },
            { error -> Log.e("VOLLEY_ERROR", error.toString()) }
        ) {
            override fun getParams(): MutableMap<String, String> {
                val params = HashMap<String, String>()
                params["nrp"] = nrp
                return params
            }
        }
        q.add(stringRequest)
    }

    private fun checkIfAlreadyFriend(nrp: String) {
        // Logika sederhana: jika NRP ada di tabel my_friends, disable tombol
        val q = Volley.newRequestQueue(this)
        val url = "http://192.168.1.11/nmp_uas/get_friends.php"

        val stringRequest = StringRequest(Request.Method.POST, url,
            { response ->
                val obj = JSONObject(response)
                if (obj.getString("result") == "success") {
                    val data = obj.getJSONArray("data")
                    for (i in 0 until data.length()) {
                        if (data.getJSONObject(i).getString("nrp") == nrp) {
                            binding.btnAddFriend.isEnabled = false
                            binding.btnAddFriend.text = "Already Friend"
                        }
                    }
                }
            },
            { }
        )
        q.add(stringRequest)
    }

    private fun addFriend(nrp: String) {
        val q = Volley.newRequestQueue(this)
        // PASTIKAN IP SAMA: 192.168.1.11
        val url = "http://192.168.1.11/nmp_uas/insert_friend.php"

        val stringRequest = object : StringRequest(Request.Method.POST, url,
            { response ->
                Log.d("DEBUG_ADD", response) // CEK INI DI LOGCAT
                try {
                    val obj = JSONObject(response)
                    if (obj.getString("result") == "success") {
                        val total = obj.optInt("total_friends", 0)
                        AlertDialog.Builder(this)
                            .setTitle("Success")
                            .setMessage("Berhasil menambah teman. Total teman: $total")
                            .setPositiveButton("OK") { _, _ ->
                                binding.btnAddFriend.isEnabled = false
                                binding.btnAddFriend.text = "Already Friend"
                            }
                            .show()
                    }
                } catch (e: Exception) {
                    Log.e("JSON_ERROR", e.toString())
                }
            },
            { error -> Log.e("VOLLEY_ERROR", error.toString()) }
        ) {
            override fun getParams(): MutableMap<String, String> {
                val params = HashMap<String, String>()
                params["nrp"] = nrp
                return params
            }
        }
        q.add(stringRequest)
    }
}