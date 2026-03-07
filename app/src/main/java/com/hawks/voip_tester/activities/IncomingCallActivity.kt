package com.hawks.voip_tester.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.hawks.voip_tester.LinphoneManager
import com.hawks.voip_tester.R
import com.hawks.voip_tester.databinding.ActivityIncomingCallBinding
import com.hawks.voip_tester.listener.LinphoneListener
import org.linphone.core.Call
import org.linphone.core.Core

class IncomingCallActivity : AppCompatActivity(), LinphoneListener {

    private val TAG: String = "varun ${this.javaClass.simpleName}"
    private lateinit var binding: ActivityIncomingCallBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityIncomingCallBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        LinphoneManager.setListener(this)

        binding.callAnswerImageview.setOnClickListener {
            LinphoneManager.answerCall()
        }
        binding.callEndImageview.setOnClickListener {
            LinphoneManager.endCall()
        }

        val call = LinphoneManager.getCall()
        val address = call?.remoteAddress
        val username = address?.username
        val displayName = address?.displayName
        val domain = address?.domain

        binding.userTextview.text = username
    }

    override fun onCallStateChanged(core: Core, call: Call) {

        when (call.state) {
            Call.State.Connected -> {
                startActivity(Intent(this, CallActivity::class.java))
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