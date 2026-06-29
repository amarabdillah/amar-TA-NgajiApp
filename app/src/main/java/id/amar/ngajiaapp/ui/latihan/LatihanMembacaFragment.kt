package id.amar.ngajiaapp.ui.latihan

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import id.amar.ngajiaapp.databinding.FragmentLatihanBinding
import id.amar.ngajiaapp.utils.SpeechRecognizerManager
import id.amar.ngajiaapp.utils.TTSManager

class LatihanMembacaFragment : Fragment() {

    private var _binding: FragmentLatihanBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var ttsManager: TTSManager
    private var speechRecognizerManager: SpeechRecognizerManager? = null
    
    // Daftar kalimat contoh yang harus dibaca beserta kata kunci toleransinya
    private val daftarLatihan = listOf(
        Pair("Bismillah", listOf("bismillah")),
        Pair("Alhamdulillah", listOf("alhamdulillah", "hamdu")),
        Pair("Subhanallah", listOf("subhanallah", "subhan")),
        Pair("Allahu Akbar", listOf("allahu", "akbar")),
        Pair("Astaghfirullah", listOf("astaghfirullah", "astaghfir", "astagfirullah", "astagfir")),
        Pair("Masya Allah", listOf("masya", "allah"))
    )

    private lateinit var kataTarget: String
    private lateinit var keywordToleransi: List<String>

    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted: Boolean ->
            if (isGranted) {
                ttsManager.speak("Izin mikrofon diberikan. Silakan ketuk tombol rekam untuk mulai.")
                initSpeechRecognizer()
            } else {
                ttsManager.speak("Izin mikrofon ditolak. Fitur latihan tidak dapat digunakan.")
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLatihanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        ttsManager = TTSManager(requireContext())
        
        // Pilih materi latihan secara acak
        val materi = daftarLatihan.random()
        kataTarget = materi.first
        keywordToleransi = materi.second
        
        binding.btnDengarkan.setOnClickListener {
            ttsManager.speak("Contoh bacaan adalah: $kataTarget")
        }

        binding.btnRekam.setOnClickListener {
            checkMicrophonePermission()
        }
    }
    
    private fun checkMicrophonePermission() {
        if (ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.RECORD_AUDIO
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            initSpeechRecognizer()
            ttsManager.speak("Mulai merekam, silakan ucapkan $kataTarget.")
            speechRecognizerManager?.startListening()
        } else {
            ttsManager.speak("Meminta izin mikrofon.")
            requestPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    private fun initSpeechRecognizer() {
        if (speechRecognizerManager == null) {
            speechRecognizerManager = SpeechRecognizerManager(
                context = requireContext(),
                onResult = { result ->
                    val text = result.lowercase()
                    
                    val isMatch = keywordToleransi.any { keyword -> 
                        text.contains(keyword.lowercase().replace("-", "").replace("'", "")) 
                    }
                    
                    if (isMatch) {
                        ttsManager.speak("Alhamdulillah, bacaan sudah baik. Anda mengucapkan $kataTarget dengan tepat.")
                        
                        // Lanjut ke soal berikutnya secara acak setelah sukses
                        val materiBaru = daftarLatihan.random()
                        kataTarget = materiBaru.first
                        keywordToleransi = materiBaru.second
                        
                        view?.postDelayed({
                            ttsManager.speak("Mari lanjut ke latihan berikutnya. Silakan ketuk tombol dengarkan untuk contoh baru.")
                        }, 5000)
                        
                    } else {
                        ttsManager.speak("Pelafalan perlu diperbaiki. Anda mengucapkan $text. Silakan coba rekam lagi.")
                    }
                },
                onError = { errorMsg ->
                    ttsManager.speak(errorMsg)
                }
            )
        }
    }
    
    override fun onResume() {
        super.onResume()
        view?.postDelayed({
            ttsManager.speak("Anda berada di menu Latihan Membaca. Ketuk tombol dengarkan untuk mendengar contoh, lalu ketuk tombol rekam untuk mulai membaca.")
        }, 1000)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        ttsManager.shutdown()
        speechRecognizerManager?.destroy()
    }
}
