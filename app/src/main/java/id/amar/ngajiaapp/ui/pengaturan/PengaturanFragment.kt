package id.amar.ngajiaapp.ui.pengaturan

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import id.amar.ngajiaapp.databinding.FragmentPengaturanBinding
import id.amar.ngajiaapp.utils.TTSManager

class PengaturanFragment : Fragment() {

    private var _binding: FragmentPengaturanBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var ttsManager: TTSManager

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPengaturanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        ttsManager = TTSManager(requireContext())
        
        binding.btnCekSuara.setOnClickListener {
            ttsManager.speak("Tes suara. Satu, dua, tiga. Jika suara ini terdengar jelas, maka volume aplikasi Anda sudah sesuai.")
        }
    }
    
    override fun onResume() {
        super.onResume()
        view?.postDelayed({
            ttsManager.speak("Anda berada di menu Pengaturan. Aplikasi ini disinkronkan dengan volume sistem Anda. Ketuk tombol untuk mengetes suara.")
        }, 1000)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        ttsManager.shutdown()
    }
}
