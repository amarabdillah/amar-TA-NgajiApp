package id.amar.ngajiaapp.ui.iqra

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.core.os.bundleOf
import androidx.navigation.fragment.findNavController
import id.amar.ngajiaapp.R
import id.amar.ngajiaapp.databinding.FragmentIqraBinding
import id.amar.ngajiaapp.utils.TTSManager

class IqraFragment : Fragment() {

    private var _binding: FragmentIqraBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var ttsManager: TTSManager

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentIqraBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        ttsManager = TTSManager(requireContext())
        
        setupButtons()
    }

    private fun setupButtons() {
        val clickListener = View.OnClickListener { view ->
            val jilid = when (view.id) {
                binding.btnIqra1.id -> 1
                binding.btnIqra2.id -> 2
                binding.btnIqra3.id -> 3
                binding.btnIqra4.id -> 4
                binding.btnIqra5.id -> 5
                binding.btnIqra6.id -> 6
                else -> 0
            }
            ttsManager.speak("Membuka materi Iqra Jilid $jilid")
            val bundle = bundleOf("jilid" to jilid)
            findNavController().navigate(R.id.action_iqraFragment_to_iqraDetailFragment, bundle)
        }

        binding.btnIqra1.setOnClickListener(clickListener)
        binding.btnIqra2.setOnClickListener(clickListener)
        binding.btnIqra3.setOnClickListener(clickListener)
        binding.btnIqra4.setOnClickListener(clickListener)
        binding.btnIqra5.setOnClickListener(clickListener)
        binding.btnIqra6.setOnClickListener(clickListener)
    }
    
    override fun onResume() {
        super.onResume()
        view?.postDelayed({
            ttsManager.speak("Anda berada di menu Belajar Iqra. Pilih Iqra jilid satu hingga enam.")
        }, 1000)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        ttsManager.shutdown()
    }
}
