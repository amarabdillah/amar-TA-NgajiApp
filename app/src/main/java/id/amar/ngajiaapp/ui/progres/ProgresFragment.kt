package id.amar.ngajiaapp.ui.progres

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import id.amar.ngajiaapp.databinding.FragmentProgresBinding
import id.amar.ngajiaapp.utils.TTSManager

class ProgresFragment : Fragment() {

    private var _binding: FragmentProgresBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var ttsManager: TTSManager

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProgresBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        ttsManager = TTSManager(requireContext())
        
        binding.btnBacakanProgres.setOnClickListener {
            bacakanProgres()
        }
    }
    
    private fun bacakanProgres() {
        ttsManager.speak("Anda telah menyelesaikan 100 persen materi Hijaiyah dan 50 persen materi Iqra. Teruslah semangat belajar!")
    }
    
    override fun onResume() {
        super.onResume()
        view?.postDelayed({
            ttsManager.speak("Anda berada di menu Progres Belajar. Ketuk tombol di bawah untuk membacakan rekapitulasi progres Anda.")
        }, 1000)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        ttsManager.shutdown()
    }
}
