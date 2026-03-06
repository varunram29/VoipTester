package com.hawks.voip_tester

import android.content.Context
import org.linphone.core.Call
import org.linphone.core.Core
import org.linphone.core.CoreListenerStub
import org.linphone.core.Factory

class LinphoneManager(val applicationContext: Context) {

    private var core: Core? = null
    private var call: Call? = null

    fun setConfig(onCallReceived: (call: Call) -> Unit) {
        val factory = Factory.instance()
        factory.setDebugMode(true, "Linphone")

        core = factory.createCore(null, null, applicationContext)
        core?.start()

        val authInfo = Factory.instance().createAuthInfo(
            "varun179",   // username
            null,
            "Varun@1234",
            null,
            null,
            "sip.linphone.org"
        )

        core?.addAuthInfo(authInfo)

        val params = core!!.createAccountParams()

        val identity = Factory.instance().createAddress("sip:varun179@sip.linphone.org")
        params.identityAddress = identity

        val address = Factory.instance().createAddress("sip:sip.linphone.org")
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
                    // show incoming call UI
                    onCallReceived(call)
                    this@LinphoneManager.call = call
                }
            }
        })
    }

    fun makeCall() {
        val address = Factory.instance().createAddress("sip:varun0179@sip.linphone.org")
        core?.inviteAddress(address!!)
    }

    fun endCall() {
        call?.terminate()
    }
}