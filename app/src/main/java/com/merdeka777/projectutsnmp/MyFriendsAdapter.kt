package com.merdeka777.projectutsnmp

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.merdeka777.projectutsnmp.databinding.MahasiswaCardBinding
import com.squareup.picasso.Picasso

class MyFriendsAdapter(private val friendsList: ArrayList<Mahasiswa>) :
    RecyclerView.Adapter<MyFriendsAdapter.MyFriendsViewHolder>() {

    class MyFriendsViewHolder(val binding: MahasiswaCardBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyFriendsViewHolder {
        val binding = MahasiswaCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MyFriendsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MyFriendsViewHolder, position: Int) {
        val friend = friendsList[position]
        val context = holder.itemView.context

        // Menyesuaikan dengan ID di mahasiswa_card.xml terbaru
        holder.binding.txtName.text = friend.nama
        holder.binding.txtNRP.text = friend.nrp
        holder.binding.txtProgram.text = friend.program

        // Handle Foto Mahasiswa
        val resId = context.resources.getIdentifier(
            friend.foto,
            "drawable",
            context.packageName
        )

        if (resId != 0) {
            Picasso.get()
                .load(resId)
                .resize(150, 150)
                .centerCrop()
                .into(holder.binding.imgMahasiswa)
        } else {
            holder.binding.imgMahasiswa.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        // Handle Tombol Email (Implicit Intent)
        holder.binding.btnEmail.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:${friend.email}")
                putExtra(Intent.EXTRA_SUBJECT, "Halo Friend!")
                putExtra(Intent.EXTRA_TEXT, "Hai ${friend.nama}, ini pesan dari aplikasi NMP.")
            }

            // Menggunakan chooser agar user bisa memilih aplikasi email
            context.startActivity(Intent.createChooser(intent, "Kirim email via..."))
        }
    }

    override fun getItemCount(): Int = friendsList.size
}