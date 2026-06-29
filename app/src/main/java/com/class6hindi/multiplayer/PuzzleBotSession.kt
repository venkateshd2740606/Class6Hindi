package com.class6hindi.multiplayer

import com.class6hindi.domain.model.Class6HindiGame
import com.class6hindi.domain.model.Difficulty
import com.class6hindi.domain.model.LearningStepMode
import com.class6hindi.domain.model.MultiplayerMode
import com.class6hindi.domain.model.MultiplayerSession
import com.class6hindi.engine.Class6HindiEngine
import com.class6hindi.engine.Class6HindiGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuzzleBotSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerGame: Class6HindiGame? = null
    private var botGame: Class6HindiGame? = null
    private var playerName = "You"
    private val botName = "AI Bot"

    fun start(player: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerName = player
        val level = Class6HindiGenerator.generate(seed, 1, difficulty)
        val game = Class6HindiEngine.createInitialGame(level)
        playerGame = game
        botGame = game
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerName,
            remotePlayerName = botName,
            activePlayerName = playerName,
            isActive = true,
            seed = seed,
            difficulty = difficulty
        )
    }

    fun getPlayerGame(): Class6HindiGame? = playerGame

    fun applyPlayerAction(game: Class6HindiGame, action: (Class6HindiGame) -> Class6HindiGame): Class6HindiGame? {
        val current = playerGame ?: return null
        if (current != game) return null
        val updated = action(current)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun applyBotMove(): Class6HindiGame? {
        var game = botGame ?: return null
        game = when (game.currentStep) {
            LearningStepMode.LEARN -> Class6HindiEngine.nextStep(game)
            LearningStepMode.TRACE -> {
                var traced = game
                repeat(8) {
                    traced = Class6HindiEngine.addTracePoint(traced, 0.5f, 0.5f)
                }
                Class6HindiEngine.completeTrace(traced)
            }
            LearningStepMode.QUIZ -> {
                val answer = Class6HindiEngine.botQuizAnswer(game) ?: return game
                Class6HindiEngine.selectQuizAnswer(game, answer)
            }
            null -> game
        }
        playerGame = game
        botGame = game
        val session = _session.value
        if (session != null && game.isCompleted) {
            _session.value = session.copy(
                remoteScore = session.remoteScore + 1,
                activePlayerName = playerName
            )
        }
        return game
    }

    fun onPlayerWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            localScore = session.localScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    fun onBotWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            remoteScore = session.remoteScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    private fun startNewRound(session: MultiplayerSession) {
        val newSeed = session.seed + session.localScore + session.remoteScore
        val level = Class6HindiGenerator.generate(newSeed, session.localScore + session.remoteScore + 1, session.difficulty)
        val game = Class6HindiEngine.createInitialGame(level)
        playerGame = game
        botGame = game
    }

    fun end() {
        _session.value = null
        playerGame = null
        botGame = null
    }
}
