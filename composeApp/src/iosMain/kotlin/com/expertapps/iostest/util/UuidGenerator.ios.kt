package com.expertapps.iostest.util

import platform.Foundation.NSUUID

actual fun randomUUID(): String = NSUUID().UUIDString()



