package id.amar.ngajiaapp.ui.hijaiyah

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import id.amar.ngajiaapp.data.model.HurufHijaiyah
import id.amar.ngajiaapp.databinding.FragmentHurufHijaiyahBinding
import id.amar.ngajiaapp.utils.TTSManager

class HurufHijaiyahFragment : Fragment() {

    private var _binding: FragmentHurufHijaiyahBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var ttsManager: TTSManager

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHurufHijaiyahBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        ttsManager = TTSManager(requireContext())
        
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        // Data dummy untuk huruf hijaiyah
        val dummyData = listOf(
            HurufHijaiyah(nama_huruf = "Alif", audio = "", deskripsi = "Huruf Alif dibaca A. Pengucapannya keluar dari rongga mulut."),
            HurufHijaiyah(nama_huruf = "Ba", audio = "", deskripsi = "Huruf Ba dibaca Ba. Pengucapannya dengan merapatkan kedua bibir."),
            HurufHijaiyah(nama_huruf = "Ta", audio = "", deskripsi = "Huruf Ta dibaca Ta. Pengucapannya dengan menempelkan ujung lidah pada pangkal gigi seri atas."),
            HurufHijaiyah(nama_huruf = "Tsa", audio = "", deskripsi = "Huruf Tsa dibaca Tsa. Pengucapannya dengan mengeluarkan sedikit ujung lidah menyentuh ujung gigi seri atas.")
            // Bisa dilanjutkan sampai Ya
        )

        val adapter = HijaiyahAdapter(dummyData) { huruf ->
            // Saat diklik, bacakan nama dan deskripsi
            ttsManager.speak("Ini adalah huruf ${huruf.nama_huruf}. ${huruf.deskripsi}")
        }

        binding.rvHijaiyah.layoutManager = LinearLayoutManager(requireContext())
        binding.rvHijaiyah.adapter = adapter
    }
    
    override fun onResume() {
        super.onResume()
        view?.postDelayed({
            ttsManager.speak("Anda berada di menu Belajar Huruf Hijaiyah. Daftar huruf hijaiyah tersedia di bawah ini. Silakan usap untuk memilih.")
        }, 1000)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        ttsManager.shutdown()
    }
}
