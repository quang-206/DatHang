package com.example.dathang_2415053122231

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class VePhimAdapter (
    private val ds: List<VePhim>,
    private val onClick: (String) -> Unit,
    private val onLongClick: (String) -> Unit
    ): RecyclerView.Adapter<VePhimAdapter.VH>(){
    class VH(v: View): RecyclerView.ViewHolder(v) {
        val txt: TextView = v.findViewById(android.R.id.text1)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_1,parent,false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val d = ds[position]
        val gio = if (d.laSuatSang_2231) "Sang" else "Toi"
        val bap = if (d.coBapNuoc_2231)"+bap" else " 0 bap"
        val tien = QuyTacVe_2231.tinhTienGoc_2231(
            d.loaiPhong_2231,
            d.soVe_2231,
            d.laSuatSang_2231,
            d.coBapNuoc_2231
        )
        holder.txt.text =
            "${d.maVe_2231} - ${d.tenKhach_2231} - ${d.tenVietTat_2231} - ${d.loaiPhong_2231} - $gio - ${d.soVe_2231} ve - $bap - ${d.nhomKhach_2231} - ${tien}"
        holder.itemView.setOnClickListener { onLongClick(d.maVe_2231)
            true }


    }

    override fun getItemCount() = ds.size
    }