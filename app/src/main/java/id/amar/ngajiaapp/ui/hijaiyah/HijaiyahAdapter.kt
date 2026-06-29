package id.amar.ngajiaapp.ui.hijaiyah

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import id.amar.ngajiaapp.data.model.HurufHijaiyah
import id.amar.ngajiaapp.databinding.ItemHijaiyahBinding

class HijaiyahAdapter(
    private val dataList: List<HurufHijaiyah>,
    private val onClick: (HurufHijaiyah) -> Unit
) : RecyclerView.Adapter<HijaiyahAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemHijaiyahBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: HurufHijaiyah) {
            binding.btnItemHijaiyah.text = "Huruf ${item.nama_huruf}"
            binding.btnItemHijaiyah.contentDescription = "Huruf ${item.nama_huruf}. Ketuk dua kali untuk mendengarkan pelafalan dan penjelasan."
            binding.btnItemHijaiyah.setOnClickListener {
                onClick(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHijaiyahBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(dataList[position])
    }

    override fun getItemCount(): Int = dataList.size
}
