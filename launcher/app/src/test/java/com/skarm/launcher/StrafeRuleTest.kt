package com.skarm.launcher

import com.skarm.launcher.touch.strafeHeld
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class StrafeRuleTest {
    private fun held(
        latched: Boolean = false,
        autoRotateOff: Boolean = false,
        left: Boolean = false,
        right: Boolean = false,
        tapDown: Boolean = false,
    ) = strafeHeld(latched, autoRotateOff, left, right, tapDown)

    @Test fun explicitLatchLocksExceptDuringRightStickAim() {
        assertTrue(held(latched = true))
        assertFalse(held(latched = true, right = true, tapDown = true))
    }

    @Test fun idleAndMovingFingerTouchesHoldFacing() {
        for (auto in listOf(false, true)) {
            for (moving in listOf(false, true)) {
                assertTrue(held(autoRotateOff = auto, left = moving, tapDown = true))
            }
        }
    }

    @Test fun rightStickHasPriorityOverFacingLock() {
        for (latch in listOf(false, true)) {
            for (auto in listOf(false, true)) {
                for (moving in listOf(false, true)) {
                    for (touching in listOf(false, true)) {
                        assertFalse(held(latched = latch, autoRotateOff = auto, left = moving, right = true, tapDown = touching))
                    }
                }
            }
        }
    }

    @Test fun leftStickAndIdleRespectAutoRotateSettingWithoutTouch() {
        assertTrue(held(autoRotateOff = true, left = true))
        assertFalse(held(autoRotateOff = true))
        assertFalse(held(left = true))
        assertFalse(held())
    }
}
