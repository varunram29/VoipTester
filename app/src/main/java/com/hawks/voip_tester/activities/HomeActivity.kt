package com.hawks.voip_tester.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.hawks.voip_tester.LinphoneManager
import com.hawks.voip_tester.R
import com.hawks.voip_tester.databinding.ActivityHomeBinding
import com.hawks.voip_tester.helpers.SharedPreference
import com.hawks.voip_tester.listener.LinphoneListener
import org.linphone.core.Call
import org.linphone.core.Core

class HomeActivity : AppCompatActivity(), LinphoneListener {
    private val TAG: String = "varun ${this.javaClass.simpleName}"
    private lateinit var binding: ActivityHomeBinding
    private var sharedPreference: SharedPreference? = null
    private var isRegistered: Boolean = false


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
        sharedPreference = SharedPreference(applicationContext, "varun")

        binding.configLayout.visibility = View.GONE
        binding.configSetupLayout.setOnClickListener {
            val visibility = binding.configLayout.visibility
            if (visibility == View.GONE) {
                binding.configLayout.visibility = View.VISIBLE
            } else if (visibility == View.VISIBLE) {
                binding.configLayout.visibility = View.GONE
            }

            binding.serverNameEdittext.setText(
                sharedPreference!!.getDataString(SharedPreference.SERVER_NAME) ?: "sip.linphone.org"
            )
            binding.userNameEdittext.setText(
                sharedPreference!!.getDataString(SharedPreference.USERNAME) ?: ""
            )
            binding.passwordEdittext.setText(
                sharedPreference!!.getDataString(SharedPreference.PASSWORD) ?: ""
            )
        }
        binding.sipUserEdittext.setText(
            sharedPreference!!.getDataString(SharedPreference.SIP_USER) ?: ""
        )


        updateConfig()


        binding.configOkButton.setOnClickListener {

            if (binding.serverNameEdittext.text.isNullOrBlank()) {
                Toast.makeText(this, "enter server name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            } else if (binding.userNameEdittext.text.isNullOrBlank()) {
                Toast.makeText(this, "enter user name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            } else if (binding.passwordEdittext.text.isNullOrBlank()) {
                Toast.makeText(this, "enter password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            sharedPreference?.setDataString(
                SharedPreference.SERVER_NAME,
                binding.serverNameEdittext.text.toString()
            )
            sharedPreference?.setDataString(
                SharedPreference.USERNAME,
                binding.userNameEdittext.text.toString()
            )
            sharedPreference?.setDataString(
                SharedPreference.PASSWORD,
                binding.passwordEdittext.text.toString()
            )

            updateConfig()
            binding.configCanceclButton.callOnClick()
        }
        binding.configCanceclButton.setOnClickListener {
            binding.configLayout.visibility = View.GONE
        }

        binding.makeCallImageview.setOnClickListener {
            if (binding.sipUserEdittext.text.isNullOrBlank()) {
                Toast.makeText(this, "username invalid", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            sharedPreference?.setDataString(
                SharedPreference.SIP_USER,
                binding.sipUserEdittext.text.toString()
            )
            if (isRegistered) {
                LinphoneManager.makeCall(binding.sipUserEdittext.text.toString())
            } else {
                binding.configLayout.visibility = View.VISIBLE
                Toast.makeText(this, "please register first", Toast.LENGTH_SHORT).show()
            }
        }

    }

    private fun updateConfig() {
        LinphoneManager.setConfig(applicationContext) { core, status ->
            isRegistered = status
            if (isRegistered) {
                val user = sharedPreference!!.getDataString(SharedPreference.USERNAME) ?: ""
                binding.userTextview.text = "user: $user"

            }
        }
    }

    override fun onResume() {
        super.onResume()
        LinphoneManager.setListener(this)
    }

    override fun onDestroy() {
        super.onDestroy()
    }

    override fun onCallStateChanged(core: Core, call: Call) {
        when (call.state) {
            Call.State.OutgoingInit -> {
                startActivity(
                    Intent(
                        applicationContext,
                        OutGoingCallActivity::class.java
                    )
                )
            }

            Call.State.IncomingReceived -> {
                val address = call.remoteAddress
                val username = address?.username
                val displayName = address?.displayName
                val domain = address?.domain

                startActivity(
                    Intent(
                        applicationContext,
                        IncomingCallActivity::class.java
                    )
                )

            }

            else -> {

            }

        }
    }
}