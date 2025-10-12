package com.merdeka777.projectutsnmp

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.merdeka777.projectutsnmp.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    companion object {
        const val EXTRA_POSITION = "extra_position"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val position = intent.getIntExtra(EXTRA_POSITION, -1)
        if (position != -1) {
            val mhs = DataMahasiswa.mahasiswa[position]

            binding.imgMahasiswa.setImageResource(mhs.foto)
            binding.txtName.text = mhs.nama
            binding.txtNRP.text = mhs.nrp

            when (mhs.program) {
                "DSAI" -> binding.radioDsai.isChecked = true
                "NCS" -> binding.radioNcs.isChecked = true
                "IMES" -> binding.radioImes.isChecked = true
                "DMT" -> binding.radioDmt.isChecked = true
                "GD" -> binding.radioGd.isChecked = true
            }
            binding.radioDsai.isClickable = false
            binding.radioNcs.isClickable = false
            binding.radioImes.isClickable = false
            binding.radioDmt.isClickable = false
            binding.radioGd.isClickable = false
            setupSpinner(mhs)

            if (mhs.isFriend) {
                // Semisal udah temenan lgsg matiin tombol
                binding.btnAddFriend.isEnabled = false
                binding.btnAddFriend.text = "ALREADY FRIEND"
            } else {
                // Misal belum jadi teman, tombolnya bisa diklik
                binding.btnAddFriend.setOnClickListener {
                    mhs.isFriend = true
                    DataMahasiswa.friend++

                    val message = "Sukses tambah ${mhs.nama} sebagai friend. " + "Friend anda sekarang adalah ${DataMahasiswa.friend}."
                    AlertDialog.Builder(this).apply {
                        setTitle("Friend Request")
                        setMessage(message)
                        setPositiveButton("OK") { dialog, _ ->
                            dialog.dismiss()
                            binding.btnAddFriend.isEnabled = false
                            binding.btnAddFriend.text = "ALREADY FRIEND"
                        }
                        create()
                        show()
                    }
                }




            }
        }
    }

    //handle spinner
    private fun setupSpinner(mhs: Mahasiswa) {
        val spinnerItems = listOf("About Me", "My Course", "My Experiences")
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, spinnerItems)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinner.adapter = spinnerAdapter

        binding.spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, itemPosition: Int, id: Long) {
                binding.txtParagraf.text = when (itemPosition) {
                    0 -> mhs.aboutMe
                    1 -> mhs.myCourse
                    2 -> mhs.myExperience
                    else -> "Informasi tidak tersedia"
                }
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }
}