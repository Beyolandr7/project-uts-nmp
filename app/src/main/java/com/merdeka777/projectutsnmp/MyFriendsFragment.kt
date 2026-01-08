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
import com.merdeka777.projectutsnmp.databinding.FragmentMyFriendsBinding
import org.json.JSONObject

class MyFriendsFragment : Fragment() {
    private lateinit var binding: FragmentMyFriendsBinding
    private var friendsList = ArrayList<Mahasiswa>()
    private lateinit var adapter: MyFriendsAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentMyFriendsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = MyFriendsAdapter(friendsList)
        binding.recMyFriends.layoutManager = LinearLayoutManager(context)
        binding.recMyFriends.adapter = adapter
        fetchFriends()
    }
    override fun onResume() {
        super.onResume()
        fetchFriends()
    }

    private fun fetchFriends() {
        val q = Volley.newRequestQueue(context)
        val url = "http://192.168.1.11/nmp_uas/get_friends.php"

        val stringRequest = StringRequest(Request.Method.POST, url,
            { response ->
                val obj = JSONObject(response)
                if (obj.getString("result") == "success") {
                    val data = obj.getJSONArray("data")
                    friendsList.clear()
                    for (i in 0 until data.length()) {
                        val s = data.getJSONObject(i)
                        friendsList.add(Mahasiswa(
                            s.optString("nama", ""),
                            s.optString("nrp", ""),
                            s.optString("program", ""),
                            s.optString("photo_url", ""), // Nama file di drawable
                            s.optString("about_me", ""),
                            "", "", false,
                            s.optString("email", "")
                        ))
                    }
                    adapter.notifyDataSetChanged()
                }
            },
            { Log.e("VOLLEY_ERROR", it.toString()) }
        )
        q.add(stringRequest)
    }
}