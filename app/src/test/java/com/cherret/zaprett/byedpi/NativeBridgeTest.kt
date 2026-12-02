package com.cherret.zaprett.byedpi

import org.junit.Assert.assertEquals
import org.junit.Test

class NativeBridgeTest {
    @Test
    fun translatesLegacyAutoTriggerInCatalogStrategies() {
        assertEquals(
            listOf("-o", "2", "--auto=t,r,s,s", "-d", "2"),
            normalizeByeDpiAutoTriggers(listOf("-o", "2", "--auto=t,r,a,s", "-d", "2")),
        )
    }

    @Test
    fun supportsSeparateAndAttachedAutoArguments() {
        assertEquals(
            listOf("-A", "s,t", "-As", "--auto", "r,s"),
            normalizeByeDpiAutoTriggers(listOf("-A", "a,t", "-Aa", "--auto", "r,a")),
        )
    }

    @Test
    fun preservesModernTriggersAndUdpOptions() {
        val args = listOf("--auto=t,r,s,n,c,p=4", "-a1", "--udp-fake", "2", "-An")
        assertEquals(args, normalizeByeDpiAutoTriggers(args))
    }
}
