package com.hawks.voip_tester.listener

import org.linphone.core.Call
import org.linphone.core.Core

interface LinphoneListener {
    fun onCallStateChanged(core: Core, call: Call)
}