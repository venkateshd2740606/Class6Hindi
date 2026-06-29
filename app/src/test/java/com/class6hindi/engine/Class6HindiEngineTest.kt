package com.class6hindi.engine

import com.class6hindi.domain.model.Difficulty
import org.junit.Assert.*
import org.junit.Test

class Class6HindiEngineTest {

    @Test fun tutorialLevel_isValid() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertTrue(Class6HindiEngine.validateLevel(level))
    }

    @Test fun nextStep_advancesFromLearnToTrace() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class6HindiEngine.createInitialGame(level)
        assertEquals(0, game.currentStepIndex)
        game = Class6HindiEngine.nextStep(game)
        assertEquals(1, game.currentStepIndex)
    }

    @Test fun completeTrace_allowsNextStep() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class6HindiEngine.createInitialGame(level)
        game = Class6HindiEngine.nextStep(game)
        game = Class6HindiEngine.completeTrace(game)
        assertTrue(game.traceCompleted)
        assertTrue(Class6HindiEngine.canNextStep(game))
    }

    @Test fun selectQuizAnswer_correctCompletesLevel() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class6HindiEngine.createInitialGame(level)
        game = Class6HindiEngine.nextStep(game)
        game = Class6HindiEngine.completeTrace(game)
        game = Class6HindiEngine.nextStep(game)
        game = Class6HindiEngine.selectQuizAnswer(game, level.quizCorrectIndex)
        assertTrue(game.isCompleted)
        assertEquals(1, game.score)
    }

    @Test fun addTracePoint_autoCompletesWhenEnoughPointsNearOutline() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class6HindiEngine.createInitialGame(level)
        game = Class6HindiEngine.nextStep(game)
        repeat(Class6HindiEngine.TRACE_MIN_POINTS) { game = Class6HindiEngine.addTracePoint(game, 0.5f, 0.5f) }
        assertTrue(game.traceCompleted)
    }

    @Test fun generatedLevel_isValid() {
        val level = Class6HindiGenerator.generate(12345L, 1, Difficulty.EASY)
        assertTrue(Class6HindiEngine.validateLevel(level))
    }

    @Test fun generator_sameSeed_producesSameQuizOptions() {
        val a = Class6HindiGenerator.generate(999L, 5, Difficulty.MEDIUM)
        val b = Class6HindiGenerator.generate(999L, 5, Difficulty.MEDIUM)
        assertEquals(a.quizOptions, b.quizOptions)
        assertEquals(a.letterIndex, b.letterIndex)
    }

    @Test fun applyHint_eliminatesWrongOption() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class6HindiEngine.createInitialGame(level)
        game = Class6HindiEngine.nextStep(game)
        game = Class6HindiEngine.completeTrace(game)
        game = Class6HindiEngine.nextStep(game)
        assertTrue(Class6HindiEngine.canApplyHint(game))
        val hinted = Class6HindiEngine.applyHint(game)
        assertTrue(hinted.eliminatedQuizOptions.isNotEmpty())
        assertFalse(hinted.eliminatedQuizOptions.contains(level.quizCorrectIndex))
    }
}
