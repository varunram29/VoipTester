package com.hawks.voip_tester.helpers

import android.content.Context
import android.content.SharedPreferences

class SharedPreference(context: Context, name: String = "varun") {
    private val sharedPreferences: SharedPreferences
    private val editor: SharedPreferences.Editor

    companion object {

        var sharedPreference: SharedPreference? = null

        const val SERVER_NAME = "server_name"
        const val USERNAME = "username"
        const val PASSWORD = "password"
        const val SIP_USER = "sip_user"

    }

    init {
        sharedPreferences = context.getSharedPreferences(name, Context.MODE_PRIVATE)
        editor = sharedPreferences.edit()
    }

    fun setDataString(key: String?, value: String?) {
        editor.putString(key, value)
        editor.apply()
    }

    fun setDataInt(key: String?, value: Int) {
        editor.putInt(key, value)
        editor.apply()
    }

    fun setDataBoolean(key: String?, value: Boolean) {
        editor.putBoolean(key, value)
        editor.apply()
    }

    fun saveDateFloat(key: String?, value: Long) {
        editor.putFloat(key, value.toFloat())
        editor.apply()
    }

    fun setDataLong(key: String?, value: Long) {
        editor.putLong(key, value)
        editor.apply()
    }

    fun remove(string: String?) {
        editor.remove(string)
        editor.apply()
    }

    fun clear() {
        editor.clear()
        editor.apply()
    }

    fun getDataString(key: String?): String? {
        return sharedPreferences.getString(key, null)
    }

    fun getDataInt(name: String?, default: Int = 0): Int {
        return sharedPreferences.getInt(name, default)
    }

    fun getDataFloat(name: String?): Float {
        return sharedPreferences.getFloat(name, 0f)
    }

    fun getDataLong(name: String?, default: Long = 0L): Long {
        return sharedPreferences.getLong(name, default)
    }

    fun getDataBoolean(key: String?): Boolean {
        return sharedPreferences.getBoolean(key, false)
    }

    val allData: Map<String, *>
        get() = sharedPreferences.all

    fun contains(string: String?): Boolean {
        return sharedPreferences.contains(string)
    }
}