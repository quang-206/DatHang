package com.example.dathang_2415053122231

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var edtMaQuay: EditText
    private lateinit var edtTenKhach: EditText
    private lateinit var edtSoVe: EditText
    private lateinit var spnLoaiPhong: Spinner
    private lateinit var rgKhungGio: RadioGroup
    private lateinit var rbSang: RadioButton
    private lateinit var rbToi: RadioButton
    private lateinit var cbBapNuoc: CheckBox
    private lateinit var btnThem: Button
    private lateinit var edtTimKiem: EditText
    private lateinit var btnTim : Button
    private lateinit var txtThongKe: TextView
    private lateinit var txtDangChon: TextView
    private lateinit var rvVe: RecyclerView

    private val dsGoc = mutableListOf<VePhim>()
    private val dsHienThi = mutableListOf<VePhim>()
    private lateinit var adapter: VePhimAdapter
    private var dem = 0
    private var maDangChon: String? = null

    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        edtMaQuay = findViewById(R.id.edtMaQuay)
        edtTenKhach = findViewById(R.id.edtTenKhach)
        edtSoVe = findViewById(R.id.edtSoVe)
        spnLoaiPhong = findViewById(R.id.spnLoaiPhong)
        rgKhungGio = findViewById(R.id.rgKhungGio)
        rbSang = findViewById(R.id.rbSang)
        rbToi = findViewById(R.id.rbToi)
        cbBapNuoc = findViewById(R.id.cbBapNuoc)
        btnThem = findViewById(R.id.btnThem)
        edtTimKiem = findViewById(R.id.edtTimKiem)
        btnTim = findViewById(R.id.btnTim)
        txtThongKe = findViewById(R.id.txtThongKe)
        txtDangChon = findViewById(R.id.txtDangChon)
        rvVe= findViewById(R.id.rvVe)

        val phong = listOf("2D", "3D", "IMAX")
        spnLoaiPhong.adapter = ArrayAdapter(
            this, android.R.layout.simple_spinner_dropdown_item,
            phong
        )
        adapter = VePhimAdapter(dsHienThi, {
            chonVe(it)
        }, {nhanGiuVe(it)})
        rvVe.layoutManager = LinearLayoutManager(this)
        rvVe.adapter = adapter
        btnThem.setOnClickListener { themVe_2231() }
        btnTim.setOnClickListener {
            locDanhSach(edtTimKiem.text.toString())
        }
    }
    fun themVe_2231(){
        val ten = edtTenKhach.text.toString().chuanHoaTen_2231()
        val sv = edtSoVe.text.toString().trim().toIntOrNull()

        if (ten.length !in 2..40){
            edtTenKhach.error = "Ten 2-40)"
            return
        }
        if (sv == null || sv !in 1..8){
            edtSoVe.error = "So ve 1-8"
            return
        }
        edtTenKhach.error = null
        edtSoVe.error = null
        dem ++
        val ma = QuyTacVe_2231.taoMaVe_2231(dem)
        val phong = spnLoaiPhong.selectedItem.toString()
        val laSang = rbSang.isChecked
        val coBap = cbBapNuoc.isChecked

        val vt = ten.vietTatTen_2231()
        val nhom = QuyTacVe_2231.phanLoaiVe_2231(sv)
        dsGoc.add(
            VePhim(ma, ten, sv, phong, laSang, coBap, vt, nhom)
        )
        edtTimKiem.text.clear()
        locDanhSach("")
        capNhatThongKe()
        edtTenKhach.text.clear()
        edtSoVe.text.clear()
        cbBapNuoc.isChecked = false
        rbToi.isChecked = true
    }
    private fun locDanhSach(tuKhoa: String){
        val k = tuKhoa.trim()

        dsHienThi.clear()
        if(k.isEmpty()) {
            dsHienThi.addAll (dsGoc)
        } else {
            dsHienThi.addAll(dsGoc.filter {
                it.maVe_2231.contains(k,true) || it.tenKhach_2231.contains(k,true)
            })
        }
        adapter.notifyDataSetChanged()
    }
    private fun capNhatThongKe(){
        val tong = dsGoc.sumOf {
            QuyTacVe_2231.tinhTienGoc_2231(
                it.loaiPhong_2231,
                it.soVe_2231,
                it.laSuatSang_2231,
                it.coBapNuoc_2231
            )
        }
        txtThongKe.text = "Tong: ${dsGoc.size} don - ${tong}d"
    }
    private fun chonVe(maVe: String){
        val d= dsGoc.find {
            it.maVe_2231 == maVe
        }?:return
        maDangChon = d.maVe_2231
        val gio = if(d.laSuatSang_2231) "Sang" else "Toi"
        val bap = if(d.coBapNuoc_2231) "Co" else "Khong"
        val tien = QuyTacVe_2231.tinhTienGoc_2231(
            d.loaiPhong_2231,
            d.soVe_2231,
            d.laSuatSang_2231,
            d.coBapNuoc_2231
        )
        txtDangChon.text =
            "${d.maVe_2231} - ${d.tenKhach_2231} - ${d.soVe_2231} - ${tien}d"
        AlertDialog.Builder(this)
            .setTitle(d.maVe_2231)
            .setMessage(
                "Ten: ${d.tenKhach_2231} \n" +
                "VT: ${d.tenVietTat_2231} \n" +
                "Phong: ${d.loaiPhong_2231} \n" +
                "So ve: ${ d.soVe_2231} \n" +
                "bap nuoc: $bap \n" +
                "Nhom: ${d.nhomKhach_2231} \n" +
                "Tien: ${tien}d"
            )
            .setPositiveButton("Dong", null)
            .setNegativeButton("Xoa ve") {_, _ ->
                xacNhanXoa(d)
        }.show()


    }
    private fun xacNhanXoa(d: VePhim) {
        AlertDialog.Builder(this)
            .setMessage("Xoa ve ${d.maVe_2231}?")
            .setNegativeButton("Huy", null)
            .setPositiveButton("Xac nhan" ){ _, _ ->
                dsGoc.removeAll{
                    it.maVe_2231 == d.maVe_2231
                }
                maDangChon = null
                txtDangChon.text = "Chua chon"
                locDanhSach(edtTimKiem.text.toString())
                capNhatThongKe()
            }.show()

    }
    private fun nhanGiuVe(maVe: String){
        val d = dsGoc.find{
            it.maVe_2231 == maVe
        }?: return
        val tien = QuyTacVe_2231.tinhTienGoc_2231(
            d.loaiPhong_2231,
            d.soVe_2231,
            d.laSuatSang_2231,
            d.coBapNuoc_2231
        )
        Toast.makeText(
            this, "${d.maVe_2231} - ${tien}d (${d.nhomKhach_2231}",
            Toast.LENGTH_SHORT
        ).show()
    }
}