package com.brandon.music2008;

import org.junit.Test;
import static org.junit.Assert.*;

public class HoldThroughBlankTest {
    private static PlaybackEngine.Request req(String name) {
        return new PlaybackEngine.Request(name, null, null, true, 1);
    }

    @Test public void blankNameKeepsActiveSong() {
        assertEquals("Harmony", Music2008Plugin.holdThroughBlank("", false, true, req("Harmony"), true));
        assertEquals("Harmony", Music2008Plugin.holdThroughBlank(null, false, true, req("Harmony"), true));
    }

    @Test public void realNameChangeStillWins() {
        assertEquals("Spooky", Music2008Plugin.holdThroughBlank("Spooky", false, true, req("Harmony"), true));
    }

    @Test public void blankDoesNotHoldWhenNothingPlayingOrPreviewOrLoggedOut() {
        assertEquals("", Music2008Plugin.holdThroughBlank("", false, true, req("Harmony"), false));
        assertEquals("", Music2008Plugin.holdThroughBlank("", false, true, null, false));
        assertNull(Music2008Plugin.holdThroughBlank(null, true, true, req("Harmony"), true));
        assertNull(Music2008Plugin.holdThroughBlank(null, false, false, req("Harmony"), true));
    }
}
