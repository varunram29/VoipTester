package com.hawks.voip_tester

import android.content.Context
import com.hawks.voip_tester.helpers.SharedPreference
import org.linphone.core.Account
import org.linphone.core.Call
import org.linphone.core.Core
import org.linphone.core.CoreListenerStub
import org.linphone.core.Factory
import org.linphone.core.RegistrationState

object LinphoneManager {

    private var core: Core? = null
    private var call: Call? = null
    private var sharedPreference: SharedPreference? = null

    fun setConfig(applicationContext: Context, isRegistered: (status: Boolean) -> Unit) {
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
                if (state == Call.State.IncomingReceived) {
                    this@LinphoneManager.call = call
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

    fun makeCall(user: String = "sip:varun0179@sip.linphone.org") {
        val address = Factory.instance().createAddress(user)
        core?.inviteAddress(address!!)
    }

    fun endCall() {
        call?.terminate()
    }
}