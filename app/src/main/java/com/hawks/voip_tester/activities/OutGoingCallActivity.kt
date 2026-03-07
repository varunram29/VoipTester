package com.hawks.voip_tester.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.hawks.voip_tester.LinphoneManager
import com.hawks.voip_tester.R
import com.hawks.voip_tester.databinding.ActivityOutGoingCallBinding
import com.hawks.voip_tester.listener.LinphoneListener
import org.linphone.core.Call
import org.linphone.core.Core

class OutGoingCallActivity : AppCompatActivity(), LinphoneListener {

    private val TAG: String = "varun ${this.javaClass.simpleName}"
    private lateinit var binding: ActivityOutGoingCallBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityOutGoingCallBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        LinphoneManager.setListener(this)

        binding.callEndImageview.setOnClickListener {
            LinphoneManager.endCall()
            finish()
        }

    }

    override fun onCallStateChanged(core: Core, call: Call) {

        when (call.state) {

            Call.State.Connected -> {
                startActivity(
                    Intent(
                        applicationContext,
                        CallActivity::class.java
                    )
                )
                finish()
            }

            Call.State.End -> {
                finish()
            }


            else -> {

            }

        }
    }
}