package id.amar.ngajiaapp.ui.evaluasi

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import id.amar.ngajiaapp.databinding.FragmentEvaluasiBinding
import id.amar.ngajiaapp.utils.TTSManager

data class Soal(val pertanyaan: String, val kunciJawabanBenar: Boolean)

class EvaluasiFragment : Fragment() {

    private var _binding: FragmentEvaluasiBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var ttsManager: TTSManager
    
    private var currentSoalIndex = 0
    private var score = 0
    
    private val daftarSoal = listOf(
        Soal("Hukum nun mati bertemu huruf ba adalah Iqlab. Benar atau salah?", true),
        Soal("Huruf setelah Ta adalah Jim. Benar atau salah?", false),
        Soal("Ikhfa artinya dibaca samar dan berdengung. Benar atau salah?", true),
        Soal("Surah Al-Ikhlas diawali dengan ayat Qul a'udzu birabbin nas. Benar atau salah?", false),
        Soal("Huruf Qalqalah ada lima, yaitu Ba, Jim, Dal, Tha, dan Qaf. Benar atau salah?", true)
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEvaluasiBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        ttsManager = TTSManager(requireContext())
        
        setupUI()
    }
    
    private fun setupUI() {
        binding.btnMulaiUjian.setOnClickListener {
            startUjian()
        }
        
        binding.btnUlangiPertanyaan.setOnClickListener {
            bacakanSoal()
        }
        
        binding.btnBenar.setOnClickListener {
            cekJawaban(true)
        }
        
        binding.btnSalah.setOnClickListener {
            cekJawaban(false)
        }
    }
    
    private fun startUjian() {
        binding.layoutMulai.visibility = View.GONE
        binding.layoutKuis.visibility = View.VISIBLE
        
        currentSoalIndex = 0
        score = 0
        
        tampilkanSoal()
    }
    
    private fun tampilkanSoal() {
        if (currentSoalIndex < daftarSoal.size) {
            binding.tvProgressSoal.text = "Soal ${currentSoalIndex + 1} dari ${daftarSoal.size}"
            binding.tvProgressSoal.contentDescription = "Ini adalah soal ke ${currentSoalIndex + 1} dari total ${daftarSoal.size} soal."
            
            bacakanSoal()
        } else {
            selesaiUjian()
        }
    }
    
    private fun bacakanSoal() {
        val soal = daftarSoal[currentSoalIndex]
        ttsManager.speak("Pertanyaan ${currentSoalIndex + 1}. ${soal.pertanyaan}")
    }
    
    private fun cekJawaban(jawabanPengguna: Boolean) {
        val soal = daftarSoal[currentSoalIndex]
        
        if (jawabanPengguna == soal.kunciJawabanBenar) {
            score++
            ttsManager.speak("Jawaban Anda tepat.")
        } else {
            ttsManager.speak("Jawaban Anda keliru.")
        }
        
        currentSoalIndex++
        
        // Jeda sejenak sebelum lanjut ke soal berikutnya atau selesai
        view?.postDelayed({
            tampilkanSoal()
        }, 2000)
    }
    
    private fun selesaiUjian() {
        binding.layoutKuis.visibility = View.GONE
        binding.layoutMulai.visibility = View.VISIBLE
        
        val pesanAkhir = "Ujian selesai. Anda berhasil menjawab benar $score dari ${daftarSoal.size} pertanyaan. Tekan mulai ujian jika ingin mengulang."
        ttsManager.speak(pesanAkhir)
    }
    
    override fun onResume() {
        super.onResume()
        view?.postDelayed({
            if (binding.layoutMulai.visibility == View.VISIBLE) {
                ttsManager.speak("Anda berada di menu Evaluasi. Uji pemahaman Anda dengan soal Benar atau Salah. Ketuk tombol Mulai Ujian di bagian bawah layar untuk memulai.")
            }
        }, 1000)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        ttsManager.shutdown()
    }
}
