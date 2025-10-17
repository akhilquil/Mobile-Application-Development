

package com.example.unscramble
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class GameViewModel : ViewModel() {

    private val wordsList = listOf("compose", "android", "kotlin", "studio", "livedata", "viewmodel")

    private var usedWords: MutableSet<String> = mutableSetOf()

    private val _currentScrambledWord = MutableLiveData<String>()

    val currentScrambledWord: LiveData<String> = _currentScrambledWord

    private val _wordCount = MutableLiveData(0)

    val wordCount: LiveData<Int> = _wordCount

    private val _score = MutableLiveData(0)

    val score: LiveData<Int> = _score

    private val _isGameOver = MutableLiveData(false)

    val isGameOver: LiveData<Boolean> = _isGameOver

    private lateinit var currentWord: String

    init {

        nextWord()

    }

    private fun scrambleWord(word: String): String {

        val chars = word.toCharArray()

        chars.shuffle()

        return String(chars)

    }

    fun checkUserGuess(guess: String) {

        if (guess.equals(currentWord, ignoreCase = true)) {

            _score.value = (_score.value ?: 0) + 10

        }

        if (_wordCount.value!! >= 5) {

            _isGameOver.value = true

        } else {

            nextWord()

        }

    }
    private fun nextWord() {

        currentWord = wordsList.random()

        while (usedWords.contains(currentWord)) {

            currentWord = wordsList.random()

        }

        usedWords.add(currentWord)

        _currentScrambledWord.value = scrambleWord(currentWord)

        _wordCount.value = (_wordCount.value ?: 0) + 1

    }

    fun resetGame() {

        usedWords.clear()

        _score.value = 0

        _wordCount.value = 0

        _isGameOver.value = false

        nextWord()

    }

}


