package com.mediscreen

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application class for MediScreen.
 * Annotated with @HiltAndroidApp to enable Hilt dependency injection.
 */
@HiltAndroidApp
class MediScreenApp : Application()
