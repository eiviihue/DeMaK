package com.demak.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/** Application entry point. Hilt's dependency graph is rooted here. */
@HiltAndroidApp
class DeMaKApplication : Application()
