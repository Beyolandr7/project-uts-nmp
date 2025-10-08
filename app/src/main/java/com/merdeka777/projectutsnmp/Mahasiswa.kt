package com.merdeka777.projectutsnmp

import org.w3c.dom.Text

data class Mahasiswa (
    var nama: String,
    var nrp: String,
    var program: String,
    var foto: Int,
    val aboutMe: String,
    val myCourse: String,
    val myExperience: String
)