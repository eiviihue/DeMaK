package com.demak.app.service.admin

import android.app.admin.DeviceAdminReceiver

/**
 * Device-admin receiver enabling DevicePolicyManager.lockNow(), so the Lock
 * Screen floating-menu action works without the accessibility service.
 */
class DeMaKDeviceAdminReceiver : DeviceAdminReceiver()
