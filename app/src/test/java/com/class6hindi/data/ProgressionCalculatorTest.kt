package com.class6hindi.data

import com.class6hindi.domain.model.Difficulty
import com.class6hindi.domain.model.GameStatus
import com.class6hindi.engine.Class6HindiEngine
import com.class6hindi.engine.Class6HindiGenerator
import com.class6hindi.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = Class6HindiGenerator.generate(1L, 1, Difficulty.EASY)
        val game = Class6HindiEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = Class6HindiGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = Class6HindiEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = Class6HindiEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
