package com.vidanp.clientapplicationv4
import android.content.res.Configuration
import expo.modules.ApplicationLifecycleDispatcher
import expo.modules.ReactNativeHostWrapper

import android.app.Application
import com.facebook.react.PackageList
import com.facebook.react.ReactApplication
import com.facebook.react.ReactHost
import com.facebook.react.ReactNativeHost
import com.facebook.react.ReactPackage
import com.facebook.react.defaults.DefaultNewArchitectureEntryPoint.load
import com.facebook.react.defaults.DefaultReactHost.getDefaultReactHost
import com.facebook.react.defaults.DefaultReactNativeHost
import com.facebook.react.soloader.OpenSourceMergedSoMapping
import com.facebook.soloader.SoLoader
import com.vidanp.clientapplicationv4.BluetoothPackage    // Required import
import com.vidanp.clientapplicationv4.BluetoothPackageImpl
import com.vidanp.clientapplicationv4.ManageExternalStoragePackage
import com.vidanp.clientapplicationv4.ManageExternalStoragePackageImpl

class MainApplication : Application(), ReactApplication {

    override val reactNativeHost: ReactNativeHost =
        ReactNativeHostWrapper(this, object : DefaultReactNativeHost(this) {
            override fun getPackages(): MutableList<ReactPackage> =
                PackageList(this).packages.apply {
                    // Bluetooth Module Registration
                    if (BuildConfig.IS_NEW_ARCHITECTURE_ENABLED) {
                        // New Architecture (Fabric/TurboModules)
                        add(BluetoothPackageImpl())
                        add(ManageExternalStoragePackageImpl())
                    } else {
                        // Legacy Architecture
                        add(BluetoothPackage())
                        add(ManageExternalStoragePackage()) 
                    }
                }.toMutableList() // Ensure mutable list for compatibility

            override fun getJSMainModuleName(): String = "index"

            override fun getUseDeveloperSupport(): Boolean = BuildConfig.DEBUG

            override val isNewArchEnabled: Boolean = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED
            override val isHermesEnabled: Boolean = BuildConfig.IS_HERMES_ENABLED
        })

    override val reactHost: ReactHost
        get() = ReactNativeHostWrapper.createReactHost(applicationContext, reactNativeHost)

    override fun onCreate() {
        super.onCreate()
        
        // Initialize SoLoader
        SoLoader.init(this, OpenSourceMergedSoMapping)
        
        // Initialize Bluetooth Service (if needed)
        // BluetoothService.initialize(this)
        
        // Load New Architecture if enabled
        if (BuildConfig.IS_NEW_ARCHITECTURE_ENABLED) {
            load()
            Log.i("MainApplication", "New Architecture (Fabric) enabled")
        }
      ApplicationLifecycleDispatcher.onApplicationCreate(this)
  }

  override fun onConfigurationChanged(newConfig: Configuration) {
    super.onConfigurationChanged(newConfig)
    ApplicationLifecycleDispatcher.onConfigurationChanged(this, newConfig)
  }
}