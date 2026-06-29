package id.amar.ngajiaapp.ui.tentang

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import id.amar.ngajiaapp.databinding.FragmentTentangBinding
import id.amar.ngajiaapp.utils.TTSManager

class TentangFragment : Fragment() {

    private var _binding: FragmentTentangBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var ttsManager: TTSManager

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTentangBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        ttsManager = TTSManager(requireContext())
        
        binding.btnBacakanTentang.setOnClickListener {
            bacakanTentang()
        }
    }
    
    private fun bacakanTentang() {
        ttsManager.speak("Ngaji Voice adalah aplikasi pembelajaran Al-Qur'an aksesibel yang dirancang khusus untuk memfasilitasi kemandirian penyandang tunanetra. Hak cipta 2024 oleh Amar Abdillah.")
    }
    
    override fun onResume() {
        super.onResume()
        view?.postDelayed({
            ttsManager.speak("Anda berada di menu Tentang Aplikasi. Ketuk tombol untuk mendengarkan informasi aplikasi.")
        }, 1000)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        ttsManager.shutdown()
    }
}
