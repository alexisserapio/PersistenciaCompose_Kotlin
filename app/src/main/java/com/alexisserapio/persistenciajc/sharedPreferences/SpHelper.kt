package com.alexisserapio.persistenciajc.sharedPreferences

import android.content.Context
import android.content.SharedPreferences
import androidx.annotation.ColorRes
import com.alexisserapio.persistenciajc.Constants
import com.alexisserapio.persistenciajc.R
import androidx.core.content.edit

object SpHelper {

    private lateinit var sp: SharedPreferences

    fun init(context: Context){
        if(!::sp.isInitialized){
            sp = context.getSharedPreferences(Constants.SP_FILE, Context.MODE_PRIVATE)
        }
    }

    fun readBgColor(): Int =
        sp.getInt(Constants.BG_COLOR, R.color.black)

    fun writeBgColor(@ColorRes color: Int){
        sp.edit {
            putInt(Constants.BG_COLOR, color)
        }
    }

}