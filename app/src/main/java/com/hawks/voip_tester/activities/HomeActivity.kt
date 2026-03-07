package com.hawks.voip_tester.activities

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

class HomeActivity : AppCompatActivity() {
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
            binding.configLayout.visibility = View.VISIBLE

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


        LinphoneManager.setConfig(applicationContext) { status ->
            isRegistered = status
        }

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

            LinphoneManager.setConfig(applicationContext) { status ->
                isRegistered = status
            }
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
            if (isRegistered) {
                LinphoneManager.makeCall(binding.sipUserEdittext.text.toString())
            } else {
                Toast.makeText(this, "please register first", Toast.LENGTH_SHORT).show()
            }
        }

    }

    override fun onDestroy() {
        super.onDestroy()
    }
}