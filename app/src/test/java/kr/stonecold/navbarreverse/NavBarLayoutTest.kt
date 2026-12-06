package kr.stonecold.navbarreverse

import org.junit.Assert.assertEquals
import org.junit.Test

class NavBarLayoutTest {
    @Test fun swapsButtonNamesAndKeepsSizesAndOtherButtons() {
        assertEquals("left[.25W],recent[.5WC];home;back[.5WC],right[.25W]", reverseNavBarLayout("left[.25W],back[.5WC];home;recent[.5WC],right[.25W]"))
    }

    @Test fun leavesGesturesAndAmbiguousLayoutsUnchanged() {
        for (layout in listOf("left;home_handle;right", "back;home;back,recent", "back;home", "back;home;recently")) {
            assertEquals(layout, reverseNavBarLayout(layout))
        }
    }
}
