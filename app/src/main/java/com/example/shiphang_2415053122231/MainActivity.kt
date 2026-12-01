package com.example.shiphang_2415053122231

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var edtTenHang: EditText
    private lateinit var edtSoKg: EditText
    private lateinit var rbThuong: RadioButton
    private lateinit var rbNhanh: RadioButton
    private lateinit var btnTinhPhi: Button
    private lateinit var btnXoa: Button
    private lateinit var txtKetQua: TextView
    private lateinit var txtMaDon: TextView

    var donCuoi_2231: DonHang? = null
    private var dem = 0
    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtTenHang = findViewById(R.id.edtTenHang)
        edtSoKg = findViewById(R.id.edtSoKg)
        rbThuong = findViewById(R.id.rbThuong)
        rbNhanh = findViewById(R.id.rbNhanh)
        btnTinhPhi = findViewById(R.id.btnTinhPhi)
        btnXoa = findViewById(R.id.btnXoa)
        txtMaDon = findViewById(R.id.txtMaDon)
        txtKetQua = findViewById(R.id.txtKetQua)

        btnTinhPhi.setOnClickListener { tinhPhi_2231() }
        btnXoa.setOnClickListener { xoa_2231() }
    }

    fun tinhPhi_2231(){
        val ten = edtTenHang.text.toString().chuanHoaHang_2231()
        val kg = edtSoKg.text.toString().trim().toIntOrNull()

        if(ten.length !in 2..30){
            baoLoi("ten 2-30 ki tu", edtTenHang)
            return
        }
        if (kg == null || kg !in 1..15){
            baoLoi("kg 1-15",edtSoKg)
            return
        }
        edtTenHang.error = null
        edtSoKg.error = null
        dem ++
        val ma = QuyTacShip_2231.taoMaDon_2231(dem)
        val phi = QuyTacShip_2231.tinhPhi_2231(kg, rbNhanh.isChecked)
        donCuoi_2231 = DonHang(ma, ten,kg, phi)
        donCuoi_2231?.let {
            txtKetQua.text = "${it.tenHang_2231}-${it.soKg_2231}-${it.phiShip_2231}d"
            txtMaDon.text = it.maDon_2231
        }
    }
    private fun baoLoi(msg: String, edt: EditText){
        donCuoi_2231 = null
        txtKetQua.text = "Loi: $msg"
        txtMaDon.text = ""
        edt.error = msg
    }
    fun xoa_2231(){
        edtTenHang.text.clear()
        edtSoKg.text.clear()
        rbThuong.isChecked = true
        edtTenHang.error = null
        edtSoKg.error = null
        txtKetQua.text = ""
        txtMaDon.text = ""
        donCuoi_2231 = null
    }
}