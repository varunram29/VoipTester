package com.hawks.voip_tester

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.hawks.voip_tester.databinding.ActivityHomeBinding
import org.linphone.core.Call

class HomeActivity : AppCompatActivity() {
    private val TAG: String = "varun ${this.javaClass.simpleName}"
    private lateinit var binding: ActivityHomeBinding

    private var linphoneManager: LinphoneManager? = null
    private var call: Call? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        linphoneManager = LinphoneManager(applicationContext)
        linphoneManager?.setConfig {
            Log.d(TAG, "onCreate: ${call?.callLog.toString()}")
            Toast.makeText(this, "Getting call", Toast.LENGTH_SHORT).show()
            this.call = it
        }

        binding.buttonMakeCall.setOnClickListener {
            linphoneManager?.makeCall()
            it.isEnabled = true
        }

    }

    override fun onDestroy() {
        super.onDestroy()
        call?.terminate()
    }
}