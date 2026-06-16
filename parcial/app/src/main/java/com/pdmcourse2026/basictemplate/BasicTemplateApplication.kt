package com.pdmcourse2026.basictemplate

import android.app.Application
import com.pdmcourse2026.basictemplate.data.AppProvider // Asegurate de que esta ruta sea la correcta hacia tu AppProvider

class BasicTemplateApplication : Application() {
    val appProvider by lazy { AppProvider(this) }
}