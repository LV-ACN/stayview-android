package com.stayview.core

import android.util.Log

/** Event names follow {screen}_{element}_{action}. Helpers append the action. */
object Analytics {
    val events: MutableList<Pair<String, Map<String, Any>>> = mutableListOf()

    fun trackScreenView(screen: String) = log("${screen}_screen_view", emptyMap())

    fun trackTap(screen: String, element: String, properties: Map<String, Any> = emptyMap()) =
        log("${screen}_${element}_click", properties)

    private fun log(name: String, properties: Map<String, Any>) {
        events += name to properties
        runCatching { Log.d("analytics", "$name $properties") }
    }
}
