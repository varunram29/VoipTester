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
        val call = LinphoneManager.getCall()
        val address = call?.remoteAddress
        val username = address?.username
        val displayName = address?.displayName
        val domain = address?.domain

        binding.userTextview.text = username

        binding.callEndImageview.setOnClickListener {
            LinphoneManager.endCall()
        }

    }

    override fun onCallStateChanged(core: Core, call: Call) {

        binding.statusTextview.text = call.state.name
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