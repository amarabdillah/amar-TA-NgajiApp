package id.amar.ngajiaapp.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import id.amar.ngajiaapp.R
import id.amar.ngajiaapp.databinding.FragmentHomeBinding
import id.amar.ngajiaapp.utils.TTSManager

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var ttsManager: TTSManager

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        ttsManager = TTSManager(requireContext())
        
        setupButtons()
    }

    private fun setupButtons() {
        binding.btnHijaiyah.setOnClickListener {
            ttsManager.speak("Membuka menu Belajar Huruf Hijaiyah")
            findNavController().navigate(R.id.action_homeFragment_to_hurufHijaiyahFragment)
        }

        binding.btnIqra.setOnClickListener {
            ttsManager.speak("Membuka menu Belajar Iqra")
            findNavController().navigate(R.id.action_homeFragment_to_iqraFragment)
        }

        binding.btnTajwid.setOnClickListener {
            ttsManager.speak("Membuka menu Belajar Tajwid")
            findNavController().navigate(R.id.action_homeFragment_to_tajwidFragment)
        }

        binding.btnLatihan.setOnClickListener {
            ttsManager.speak("Membuka menu Latihan Membaca")
            findNavController().navigate(R.id.action_homeFragment_to_latihanFragment)
        }

        binding.btnHafalan.setOnClickListener {
            ttsManager.speak("Membuka menu Hafalan Surah Pendek")
            findNavController().navigate(R.id.action_homeFragment_to_hafalanFragment)
        }

        binding.btnEvaluasi.setOnClickListener {
            ttsManager.speak("Membuka menu Evaluasi")
            findNavController().navigate(R.id.action_homeFragment_to_evaluasiFragment)
        }

        binding.btnProgres.setOnClickListener {
            ttsManager.speak("Membuka menu Progres Belajar")
            findNavController().navigate(R.id.action_homeFragment_to_progresFragment)
        }

        binding.btnPengaturan.setOnClickListener {
            ttsManager.speak("Membuka menu Pengaturan")
            findNavController().navigate(R.id.action_homeFragment_to_pengaturanFragment)
        }

        binding.btnTentang.setOnClickListener {
            ttsManager.speak("Membuka menu Tentang Aplikasi")
            findNavController().navigate(R.id.action_homeFragment_to_tentangFragment)
        }
    }
    
    override fun onResume() {
        super.onResume()
        // Memberikan instruksi singkat saat halaman pertama kali dibuka
        view?.postDelayed({
            ttsManager.speak("Anda berada di Menu Utama Ngaji Voice. Silakan usap layar untuk mendengarkan pilihan menu.")
        }, 1000)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        ttsManager.shutdown()
    }
}
