// File: android/app/src/main/java/com/client_application_v4/BluetoothPackage.kt
package com.vidanp.clientapplicationv4

import com.facebook.react.ReactPackage
import com.facebook.react.bridge.NativeModule
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.uimanager.ViewManager

class BluetoothPackage : ReactPackage {
    /**
     * Creates native modules for use in JavaScript
     */
    override fun createNativeModules(reactContext: ReactApplicationContext): MutableList<NativeModule> {
        return mutableListOf(BluetoothModule(reactContext))
    }

    /**
     * Creates view managers (not used for Bluetooth module)
     */
    override fun createViewManagers(reactContext: ReactApplicationContext): MutableList<ViewManager<*, *>> {
        return mutableListOf() // Empty list since we don't have any custom views
    }
}