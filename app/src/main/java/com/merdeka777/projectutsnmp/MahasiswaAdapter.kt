package com.merdeka777.projectutsnmp

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.merdeka777.projectutsnmp.databinding.MahasiswaCardBinding
import com.squareup.picasso.Picasso

class MahasiswaAdapter(private val mahasiswaList: ArrayList<Mahasiswa>) :
    RecyclerView.Adapter<MahasiswaAdapter.MahasiswaViewHolder>() {

    class MahasiswaViewHolder(val binding: MahasiswaCardBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MahasiswaViewHolder {
        val binding = MahasiswaCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MahasiswaViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: MahasiswaViewHolder,
        position: Int
    ) {
        val mahasiswa = mahasiswaList[position]
        val context = holder.itemView.context

        holder.binding.txtName.text = mahasiswa.nama
        holder.binding.txtNRP.text = mahasiswa.nrp
        holder.binding.txtProgram.text = mahasiswa.program

        val resourceId = context.resources.getIdentifier(
            mahasiswa.foto,
            "drawable",
            context.packageName
        )

        if (resourceId != 0) {
            Picasso.get()
                .load(resourceId)
                .resize(150, 150)
                .centerCrop()
                .into(holder.binding.imgMahasiswa)
        } else {
            holder.binding.imgMahasiswa.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        holder.itemView.setOnClickListener {
            val intent = Intent(context, DetailActivity::class.java)

            // Mengirim NRP sebagai identifier unik untuk query database di DetailActivity
            intent.putExtra("EXTRA_NRP", mahasiswa.nrp)

            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return mahasiswaList.size
    }
}