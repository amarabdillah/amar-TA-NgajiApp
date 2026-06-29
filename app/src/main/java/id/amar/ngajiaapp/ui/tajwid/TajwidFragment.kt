package id.amar.ngajiaapp.ui.tajwid

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import id.amar.ngajiaapp.databinding.FragmentTajwidBinding
import id.amar.ngajiaapp.utils.TTSManager

class TajwidFragment : Fragment() {

    private var _binding: FragmentTajwidBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var ttsManager: TTSManager

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTajwidBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        ttsManager = TTSManager(requireContext())
        
        setupButtons()
    }

    private fun setupButtons() {
        binding.btnTajwidIzhar.setOnClickListener {
            ttsManager.speak("Izhar artinya jelas. Apabila nun sukun atau tanwin bertemu dengan salah satu huruf halqi, maka dibaca jelas.")
        }
        binding.btnTajwidIdgham.setOnClickListener {
            ttsManager.speak("Idgham artinya memasukkan. Terbagi menjadi Bighunnah dan Bilaghunnah.")
        }
        binding.btnTajwidIkhfa.setOnClickListener {
            ttsManager.speak("Ikhfa artinya samar. Apabila nun sukun atau tanwin bertemu huruf ikhfa, dibaca samar berdengung.")
        }
        binding.btnTajwidIqlab.setOnClickListener {
            ttsManager.speak("Iqlab artinya menukar. Apabila nun sukun atau tanwin bertemu huruf ba, suara nun ditukar menjadi mim berdengung.")
        }
        binding.btnTajwidMad.setOnClickListener {
            ttsManager.speak("Mad artinya memanjangkan suara. Ada mad thabi'i dan mad far'i.")
        }
        binding.btnTajwidQalqalah.setOnClickListener {
            ttsManager.speak("Qalqalah artinya pantulan. Hurufnya adalah ba, jim, dal, tha, qaf.")
        }
    }
    
    override fun onResume() {
        super.onResume()
        view?.postDelayed({
            ttsManager.speak("Anda berada di menu Belajar Tajwid. Silakan usap untuk memilih materi tajwid.")
        }, 1000)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        ttsManager.shutdown()
    }
}
