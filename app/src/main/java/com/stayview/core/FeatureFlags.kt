package com.stayview.core

data class FeatureFlag(val key: String, val enabled: Boolean, val description: String)

object FeatureFlags {
    // room-listing-v2 is intentionally NOT registered at the start of the lab.
    val FLAGS: Map<String, FeatureFlag> = mapOf(
        "new-checkout" to FeatureFlag("new-checkout", false, "Checkout redesign"),
        "dark-mode" to FeatureFlag("dark-mode", true, "Dark mode support"),
    )

    fun getFlag(key: String): FeatureFlag? = FLAGS[key]

    fun getAllFlags(): List<FeatureFlag> = FLAGS.values.toList()

    /** A missing key returns false. */
    fun isEnabled(key: String): Boolean = FLAGS[key]?.enabled ?: false
}
