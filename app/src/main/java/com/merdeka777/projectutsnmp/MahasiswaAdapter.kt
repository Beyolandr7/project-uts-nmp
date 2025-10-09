package com.merdeka777.projectutsnmp

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.merdeka777.projectutsnmp.databinding.MahasiswaCardBinding

class MahasiswaAdapter(): RecyclerView.Adapter<MahasiswaAdapter.MahasiswaViewHolder>() {
    class MahasiswaViewHolder(val binding: MahasiswaCardBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MahasiswaAdapter.MahasiswaViewHolder {
        val binding = MahasiswaCardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false)
        return MahasiswaViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: MahasiswaAdapter.MahasiswaViewHolder,
        position: Int
    ) {
        holder.binding.imgMahasiswa.setImageResource(DataMahasiswa.mahasiswa[position].foto)
        holder.binding.txtName.setText(DataMahasiswa.mahasiswa[position].nama)
        holder.binding.txtNRP.setText(DataMahasiswa.mahasiswa[position].nrp)
        holder.binding.txtProgram.setText(DataMahasiswa.mahasiswa[position].program)

        //handle item klik
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetailActivity::class.java)
            // Kirim posisi mahasiswa yang diklik
            intent.putExtra(DetailActivity.EXTRA_POSITION, position)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return DataMahasiswa.mahasiswa.size
    }
}