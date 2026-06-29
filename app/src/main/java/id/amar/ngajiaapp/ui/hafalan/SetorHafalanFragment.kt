package id.amar.ngajiaapp.ui.hafalan

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import id.amar.ngajiaapp.databinding.FragmentSetorHafalanBinding
import id.amar.ngajiaapp.utils.SpeechRecognizerManager
import id.amar.ngajiaapp.utils.TTSManager

class SetorHafalanFragment : Fragment() {

    private var _binding: FragmentSetorHafalanBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var ttsManager: TTSManager
    private var speechRecognizerManager: SpeechRecognizerManager? = null
    
    private var surahName: String = "Al-Fatihah"
    private var targetText: String = ""
    private var keywordToleransi: List<String> = listOf()

    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted: Boolean ->
            if (isGranted) {
                ttsManager.speak("Izin mikrofon diberikan. Silakan ketuk tombol rekam untuk mulai.")
                initSpeechRecognizer()
            } else {
                ttsManager.speak("Izin mikrofon ditolak. Fitur setor hafalan tidak dapat digunakan.")
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSetorHafalanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        surahName = arguments?.getString("surahName") ?: "Al-Fatihah"
        
        ttsManager = TTSManager(requireContext())
        setupSurahData()
        
        binding.tvTitleSurah.text = "Setor $surahName"
        binding.tvTitleSurah.contentDescription = "Halaman Setor Hafalan $surahName."
        
        binding.btnDengarkan.setOnClickListener {
            ttsManager.speak("Contoh bacaan $surahName: $targetText")
        }

        binding.btnRekam.setOnClickListener {
            checkMicrophonePermission()
        }
    }
    
    private fun setupSurahData() {
        when (surahName) {
            "Al-Fatihah" -> {
                targetText = "Bismillahir rahmanir rahim. Alhamdulillahi rabbil alamin. Ar-rahmanir rahim. Maliki yaumid din. Iyyaka na'budu wa iyyaka nasta'in. Ihdinas siratal mustaqim. Siratal lazina an'amta 'alaihim ghairil maghdubi 'alaihim wa lad-dallin."
                keywordToleransi = listOf("bismillah", "rahim", "alhamdulillah", "alamin", "ar-rahman")
            }
            "Al-Ikhlas" -> {
                targetText = "Qul huwallahu ahad. Allahus samad. Lam yalid walam yulad. Walam yakul lahu kufuwan ahad."
                keywordToleransi = listOf("ahad", "samad", "yalid", "kufuwan")
            }
            "Al-Falaq" -> {
                targetText = "Qul a'udzu birabbil falaq. Min syarri ma khalaq. Wa min syarri ghasiqin idza waqab. Wa min syarri naffasati fil 'uqad. Wa min syarri hasidin idza hasad."
                keywordToleransi = listOf("falaq", "khalaq", "syarri")
            }
            "An-Nas" -> {
                targetText = "Qul a'udzu birabbin nas. Malikin nas. Ilahin nas. Min syarril waswasil khannas. Alladzi yuwaswisu fi sudurin nas. Minal jinnati wan nas."
                keywordToleransi = listOf("nas", "malikin")
            }
            "Al-Kautsar" -> {
                targetText = "Inna a'thainakal kautsar. Fashalli lirabbika wanhar. Inna syani'aka huwal abtar."
                keywordToleransi = listOf("kautsar", "wanhar", "fashalli")
            }
            "Al-'Asr" -> {
                targetText = "Wal 'asr. Innal insana lafi khusr. Illalladzina amanu wa 'amilus shalihati wa tawasau bil haqqi wa tawasau bis sabr."
                keywordToleransi = listOf("asr", "khusr", "insana")
            }
            else -> {
                targetText = "Bismillah"
                keywordToleransi = listOf("bismillah")
            }
        }
    }
    
    private fun checkMicrophonePermission() {
        if (ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.RECORD_AUDIO
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            initSpeechRecognizer()
            ttsManager.speak("Mulai merekam, silakan baca $surahName.")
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
                    
                    // Cek apakah ada kecocokan minimal 1 kata kunci
                    val isMatch = keywordToleransi.any { keyword -> 
                        text.contains(keyword.lowercase().replace("-", "").replace("'", "")) 
                    }
                    
                    if (isMatch) {
                        ttsManager.speak("Alhamdulillah, hafalan Anda sangat baik untuk $surahName.")
                    } else {
                        ttsManager.speak("Pelafalan masih belum tepat atau kurang jelas. Anda tadi mengucapkan $text. Silakan coba lagi.")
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
            ttsManager.speak("Anda berada di menu Setor Hafalan $surahName. Ketuk tombol dengarkan untuk mendengar contoh, lalu ketuk tombol rekam untuk menyetorkan hafalan.")
        }, 1000)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        ttsManager.shutdown()
        speechRecognizerManager?.destroy()
    }
}
