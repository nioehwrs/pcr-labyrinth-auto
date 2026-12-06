package com.lmj.labyrinthauto

import com.lmj.labyrinthauto.logic.Area3Score
import org.junit.Assert.*
import org.junit.Test

class Area3ScoreTest {
    @Test fun checkpointOnlyOnArea3ShopExitToBoss() {
        assertTrue(Area3Score.checkpoint(30601, 30701))
        assertFalse(Area3Score.checkpoint(30501, 30601))
        assertFalse(Area3Score.checkpoint(50701, 50801))
    }
    @Test fun onlyStrictlyBelowPositiveMinimumRetreats() {
        val s = Area3Score.score(24, 8)
        assertEquals(40L, s)
        assertTrue(Area3Score.shouldRetreat(s, 41))
        for (minimum in listOf(40, 39, 0)) assertFalse(Area3Score.shouldRetreat(s, minimum))
        assertTrue(Area3Score.shouldRetreat(Area3Score.score(0, 0), 1))
        assertFalse(Area3Score.shouldRetreat(Area3Score.score(-1, 0), 1))
        assertFalse(Area3Score.shouldRetreat(Area3Score.score(0, -1), 1))
    }
}
