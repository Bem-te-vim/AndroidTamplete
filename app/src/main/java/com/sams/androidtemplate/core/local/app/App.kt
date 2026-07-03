package com.sams.androidtemplate.core.local.app

import android.app.Application
import com.sams.androidtemplate.core.local.app_data_base.AppDataBase

class App : Application() {

    val db: AppDataBase by lazy {
        AppDataBase.getDataBase(this)
    }


}
