package com.mendhie.shoppy.data.manager

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import javax.inject.Inject

class AuthManager @Inject constructor(app: Application) {
    private val TAG = "IntroductionManager"
    private var pref: SharedPreferences =
        app.getSharedPreferences("${app.packageName}_preferences",
            Context.MODE_PRIVATE)

    fun setFirst(isFirst: Boolean) {
        val editor = pref.edit()
        editor.putBoolean("check", isFirst)
        editor.apply()
    }

    fun check(): Boolean{
        val check = pref.getBoolean("check", false)
        Log.i(TAG, "check: is $check")
        return check
    }

    fun setLogin(isLogin: Boolean){
        val editor = pref.edit()
        editor.putBoolean("login", isLogin)
        editor.apply()
    }

    fun login(): Boolean = pref.getBoolean("login", false)


    fun setSignup(isLogin: Boolean){
        val editor = pref.edit()
        editor.putBoolean("signup", isLogin)
        editor.apply()
    }

    fun signup(): Boolean = pref.getBoolean("signup", false)

    fun logout(){
        val editor = pref.edit()
        editor.putBoolean("login", false)
        editor.putBoolean("signup", false)
        editor.apply()
    }

}