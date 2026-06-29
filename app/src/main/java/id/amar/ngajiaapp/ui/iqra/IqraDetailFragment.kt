package id.amar.ngajiaapp.ui.iqra

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import id.amar.ngajiaapp.databinding.FragmentIqraDetailBinding
import id.amar.ngajiaapp.utils.TTSManager

class IqraDetailFragment : Fragment() {

    private var _binding: FragmentIqraDetailBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var ttsManager: TTSManager
    
    private var jilid: Int = 1

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentIqraDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        jilid = arguments?.getInt("jilid") ?: 1
        
        ttsManager = TTSManager(requireContext())
        
        binding.tvTitleIqra.text = "Iqra Jilid $jilid"
        binding.tvTitleIqra.contentDescription = "Halaman Materi Detail Iqra Jilid $jilid."
        
        setupButtons()
    }

    private fun setupButtons() {
        var text1 = ""
        var text2 = ""
        var text3 = ""
        var speak1 = ""
        var speak2 = ""
        var speak3 = ""

        when (jilid) {
            1 -> {
                text1 = "A - Ba"; speak1 = "A. Ba."
                text2 = "Ta - Tsa"; speak2 = "Ta. Tsa."
                text3 = "Ja - Ha - Kho"; speak3 = "Ja. Ha. Kho."
            }
            2 -> {
                text1 = "Baa - Taa"; speak1 = "Baa panjang. Taa panjang."
                text2 = "Jaa - Haa"; speak2 = "Jaa panjang. Haa panjang."
                text3 = "Khoo - Daa"; speak3 = "Khoo panjang. Daa panjang."
            }
            3 -> {
                text1 = "Bi - Ti - Ji"; speak1 = "Baris bawah atau Kasrah: Bi, Ti, Ji."
                text2 = "Hi - Khi - Di"; speak2 = "Kasrah: Hi, Khi, Di."
                text3 = "Bii - Tii"; speak3 = "Kasrah panjang: Bii, Tii."
            }
            4 -> {
                text1 = "Bu - Tu - Ju"; speak1 = "Baris depan atau Dhammah: Bu, Tu, Ju."
                text2 = "Hu - Khu - Du"; speak2 = "Dhammah: Hu, Khu, Du."
                text3 = "Buu - Tuu"; speak3 = "Dhammah panjang: Buu, Tuu."
            }
            5 -> {
                text1 = "Ban - Bin - Bun"; speak1 = "Tanwin: Ban, Bin, Bun."
                text2 = "Tan - Tin - Tun"; speak2 = "Tanwin: Tan, Tin, Tun."
                text3 = "Jan - Jin - Jun"; speak3 = "Tanwin: Jan, Jin, Jun."
            }
            6 -> {
                text1 = "Alif Lam Qomariyah"; speak1 = "Alif Lam Qomariyah, contohnya Al-Hamdu."
                text2 = "Alif Lam Syamsiyah"; speak2 = "Alif Lam Syamsiyah, contohnya Ar-Rahman."
                text3 = "Lafadz Allah"; speak3 = "Cara membaca lafadz Allah, contohnya Bismillah."
            }
            else -> {
                text1 = "Materi 1"; speak1 = "Materi satu."
                text2 = "Materi 2"; speak2 = "Materi dua."
                text3 = "Materi 3"; speak3 = "Materi tiga."
            }
        }

        binding.btnMateri1.apply {
            text = text1
            contentDescription = "Pelajaran pertama, $text1. Ketuk dua kali untuk mendengarkan."
            setOnClickListener { ttsManager.speak(speak1) }
        }
        binding.btnMateri2.apply {
            text = text2
            contentDescription = "Pelajaran kedua, $text2. Ketuk dua kali untuk mendengarkan."
            setOnClickListener { ttsManager.speak(speak2) }
        }
        binding.btnMateri3.apply {
            text = text3
            contentDescription = "Pelajaran ketiga, $text3. Ketuk dua kali untuk mendengarkan."
            setOnClickListener { ttsManager.speak(speak3) }
        }
    }
    
    override fun onResume() {
        super.onResume()
        view?.postDelayed({
            ttsManager.speak("Anda berada di materi Iqra Jilid $jilid. Silakan usap layar untuk mendengarkan latihan membaca.")
        }, 1000)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        ttsManager.shutdown()
    }
}
