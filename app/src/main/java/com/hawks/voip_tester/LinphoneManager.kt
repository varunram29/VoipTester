package com.hawks.voip_tester

import android.content.Context
import android.content.Intent
import android.util.Log
import com.hawks.voip_tester.activities.CallActivity
import com.hawks.voip_tester.activities.HomeActivity
import com.hawks.voip_tester.activities.OutGoingCallActivity
import com.hawks.voip_tester.helpers.SharedPreference
import com.hawks.voip_tester.listener.LinphoneListener
import org.linphone.core.Account
import org.linphone.core.Call
import org.linphone.core.Core
import org.linphone.core.CoreListenerStub
import org.linphone.core.Factory
import org.linphone.core.RegistrationState

object LinphoneManager {

    private val TAG = "varun ${this.javaClass.simpleName}"
    private var core: Core? = null
    private var call: Call? = null
    private var sharedPreference: SharedPreference? = null
    private var linphoneListener: LinphoneListener? = null

    fun setListener(listener: LinphoneListener) {
        linphoneListener = listener
    }

    fun getCall(): Call? {
        return call
    }

    fun setConfig(
        activity: HomeActivity,
        applicationContext: Context,
        isRegistered: (status: Boolean) -> Unit
    ) {
        sharedPreference = SharedPreference(applicationContext, "varun")
        val serverName =
            sharedPreference!!.getDataString(SharedPreference.SERVER_NAME) ?: return
        val username = sharedPreference!!.getDataString(SharedPreference.USERNAME) ?: return
        val password = sharedPreference!!.getDataString(SharedPreference.PASSWORD) ?: return

        val factory = Factory.instance()
        factory.setDebugMode(true, "Linphone")

        core = factory.createCore(null, null, applicationContext)
        core?.start()

        val authInfo = Factory.instance().createAuthInfo(
            username,   // username
            null,
            password,
            null,
            null,
            serverName
        )

        core?.addAuthInfo(authInfo)

        val params = core!!.createAccountParams()

        val identity = Factory.instance().createAddress("sip:$username@$serverName")
        params.identityAddress = identity

        val address = Factory.instance().createAddress("sip:$serverName")
        params.serverAddress = address
        params.isRegisterEnabled = true

        val account = core!!.createAccount(params)
        core!!.addAccount(account)
        core!!.defaultAccount = account


        core?.addListener(object : CoreListenerStub() {
            override fun onCallStateChanged(
                core: Core,
                call: Call,
                state: Call.State,
                message: String
            ) {
                this@LinphoneManager.call = call
                linphoneListener?.onCallStateChanged(core = core, call = call)


                when (state) {

                    Call.State.End -> {

                    }

                    Call.State.IncomingReceived -> {

                    }

                    else -> {

                    }

                }
            }

            override fun onAccountRegistrationStateChanged(
                core: Core,
                account: Account,
                state: RegistrationState?,
                message: String
            ) {
                super.onAccountRegistrationStateChanged(core, account, state, message)
                val registered = state == RegistrationState.Ok
                isRegistered(registered)
            }
        })
    }

    fun makeCall(user: String = "varun0179") {
        val serverName =
            sharedPreference!!.getDataString(SharedPreference.SERVER_NAME) ?: "sip.linphone.org"
        val address = Factory.instance().createAddress("sip:$user@$serverName")
        core?.inviteAddress(address!!)
    }

    fun endCall() {
        call?.terminate()
    }

    fun answerCall() {
        call?.accept()
    }
}