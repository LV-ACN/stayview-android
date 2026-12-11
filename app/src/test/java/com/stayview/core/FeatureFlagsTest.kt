package com.stayview.core

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FeatureFlagsTest {
    @Test fun missingKey_returnsFalse() = assertFalse(FeatureFlags.isEnabled("does-not-exist"))

    @Test fun registeredFlag_usesItsDefault() {
        assertTrue(FeatureFlags.isEnabled("dark-mode"))
        assertFalse(FeatureFlags.isEnabled("new-checkout"))
    }
}
