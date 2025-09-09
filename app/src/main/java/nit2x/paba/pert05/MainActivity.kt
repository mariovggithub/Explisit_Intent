package nit2x.paba.pert05

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    lateinit var _varCoba: String  // Error Test

    // Click Kanan -> Generate -> Override Methods... ->
    override fun onStart() {
        super.onStart()
//        Log.d("AppSaya", _varCoba)
        Log.d("AppSaya", "onStart Berjalan")
    }

    override fun onPause() {
        super.onPause()
        Log.d("AppSaya", "onPause Berjalan")
    }

    override fun onResume() {
        super.onResume()
        Log.d("AppSaya", "onResume Berjalan")
    }

    override fun onStop() {
        super.onStop()
        Log.d("AppSaya", "onStop Berjalan")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("AppSaya", "onDestroy Berjalan")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        Log.d("AppSaya", "onCreate Berjalan")

        // Button untuk pindah ke halaman 2
        var _btnExplisit1 = findViewById<Button>(R.id.btnExplisit1)
        _btnExplisit1.setOnClickListener {
            val intent = Intent(
                this@MainActivity,
                MainActivity2::class.java
            )
            startActivity(intent)
        }

        // kirim data ke halaman 3
        val _datakirim = findViewById<EditText>(R.id.dataKirim)
        val _btnExplisit2 = findViewById<Button>(R.id.btnExplisit2)
        _btnExplisit2.setOnClickListener {
            val intentWithData = Intent(
                this@MainActivity,
                MainActivity3::class.java
            ).apply {
                putExtra(MainActivity3.dataTerima, _datakirim.text.toString())
            }
            startActivity(intentWithData)
        }

//        // Pindah ke Halaman 4 dengan Parcelable (Button juga dipakai Arraylist)
//        val isiPegawai = Pegawai(
//            1,
//            "Solman",
//            "Data Analyst"
//        )

        // Pindah ke Halaman 4 dengan Parcelable (ArrayList)
        val isiPegawai: ArrayList<Pegawai> = arrayListOf()
        isiPegawai.add(Pegawai(1, "Anita", "Test"))
        isiPegawai.add(Pegawai(2, "Tatik", "Marketing"))

        val _btnExplisit3 = findViewById<Button>(R.id.btnExplisit3)
        _btnExplisit3.setOnClickListener {
            val intentWithData = Intent(
                this@MainActivity,
                MainActivity4::class.java
            ).apply {
                putExtra(
                    MainActivity4.dataPegawai,
                    isiPegawai
                )
            }
            startActivity(intentWithData)
        }

        // Pindah ke Halaman Lain dan menerima Return
        _returnHasil = findViewById(R.id.returnHasil)
        val _btnExplisit4 = findViewById<Button>(R.id.btnExplisit4)
        _btnExplisit4.setOnClickListener {
            val intentWithResult = Intent(
                this@MainActivity,
                MainActivity5::class.java
            )
            resultLauncher.launch(intentWithResult)
        }
    }

    // Pindah ke Halaman Lain dan menerima Return
    private lateinit var _returnHasil: TextView
    private val resultLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK && result.data != null) {
            val selectedItem = result.data?.getStringExtra(
                MainActivity5.SelectedItem
            )
            _returnHasil.text = selectedItem
        }
    }
}