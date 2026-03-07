package com.hawks.voip_tester.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.hawks.voip_tester.LinphoneManager
import com.hawks.voip_tester.R
import com.hawks.voip_tester.databinding.ActivityCallBinding
import com.hawks.voip_tester.listener.LinphoneListener
import org.linphone.core.Call
import org.linphone.core.Core

class CallActivity : AppCompatActivity(), LinphoneListener {

    private val TAG: String = "varun ${this.javaClass.simpleName}"
    private lateinit var binding: ActivityCallBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCallBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        LinphoneManager.setListener(this)
    }


    override fun onCallStateChanged(core: Core, call: Call) {
        when (call.state) {
            Call.State.End -> {
                finish()
            }

            else -> {

            }

        }
    }
}