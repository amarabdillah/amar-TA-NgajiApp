package id.amar.ngajiaapp.ui.hafalan

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import id.amar.ngajiaapp.R
import id.amar.ngajiaapp.databinding.FragmentHafalanBinding
import id.amar.ngajiaapp.utils.TTSManager

class HafalanFragment : Fragment() {

    private var _binding: FragmentHafalanBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var ttsManager: TTSManager

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHafalanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        ttsManager = TTSManager(requireContext())
        
        setupButtons()
    }

    private fun navigateToSetor(surahName: String) {
        ttsManager.speak("Membuka hafalan Surah $surahName.")
        val bundle = bundleOf("surahName" to surahName)
        findNavController().navigate(R.id.action_hafalanFragment_to_setorHafalanFragment, bundle)
    }

    private fun setupButtons() {
        binding.btnSurahAlfatihah.setOnClickListener { navigateToSetor("Al-Fatihah") }
        binding.btnSurahAlikhlas.setOnClickListener { navigateToSetor("Al-Ikhlas") }
        binding.btnSurahAlfalaq.setOnClickListener { navigateToSetor("Al-Falaq") }
        binding.btnSurahAnnas.setOnClickListener { navigateToSetor("An-Nas") }
        binding.btnSurahAlkautsar.setOnClickListener { navigateToSetor("Al-Kautsar") }
        binding.btnSurahAlasr.setOnClickListener { navigateToSetor("Al-'Asr") }
    }
    
    override fun onResume() {
        super.onResume()
        view?.postDelayed({
            ttsManager.speak("Anda berada di menu Hafalan Surah Pendek. Silakan pilih surah yang ingin dihafal.")
        }, 1000)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        ttsManager.shutdown()
    }
}
