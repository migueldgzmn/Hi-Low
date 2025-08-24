package com.example.final_hi_low

import android.os.Bundle
import android.os.Handler
import android.util.Log
import android.view.Gravity
import android.view.animation.AnimationUtils
import android.view.animation.LayoutAnimationController
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Sikant : AppCompatActivity() {

    private lateinit var txtDisplay: TextView
    private lateinit var yourCardImageView: ImageView
    private lateinit var guessCardImageView: ImageView
    private lateinit var highButton: ImageButton
    private lateinit var lowButton: ImageButton
    private lateinit var startButton: ImageButton
    private lateinit var resultTextView: TextView
    private lateinit var guessesTextView: TextView
    private lateinit var scoreTextView: TextView

    private var currentCardValue = 0
    private var nextCardValue = 0
    private var gameStarted = false
    private var guessCount = 5
    private var correctGuesses = 0

    private val cardImages = listOf(
        R.drawable.card_1,
        R.drawable.card_2,
        R.drawable.card_3,
        R.drawable.card_4,
        R.drawable.card_5,
        R.drawable.card_6,
        R.drawable.card_7,
        R.drawable.card_8,
        R.drawable.card_9,
        R.drawable.card_10,
        R.drawable.card_11,
        R.drawable.card_12,
        R.drawable.card_13,
        R.drawable.card_14,
        R.drawable.card_15,
        R.drawable.card_16,
        R.drawable.card_17,
        R.drawable.card_18,
        R.drawable.card_19,
        R.drawable.card_20,
        R.drawable.card_21,
        R.drawable.card_22,
        R.drawable.card_23,
        R.drawable.card_24,
        R.drawable.card_25,
        R.drawable.card_26,
        R.drawable.card_27,
        R.drawable.card_28,
        R.drawable.card_29,
        R.drawable.card_30,
        R.drawable.card_31,
        R.drawable.card_32,
        R.drawable.card_33,
        R.drawable.card_34,
        R.drawable.card_35,
        R.drawable.card_36,
        R.drawable.card_37,
        R.drawable.card_38,
        R.drawable.card_39,
        R.drawable.card_40
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sikant)

        try {
            val animation = AnimationUtils.loadAnimation(this, R.anim.page_anim)
            val controller = LayoutAnimationController(animation)
            val linearLayout = findViewById<LinearLayout>(R.id.sikant)
            linearLayout.layoutAnimation = controller
            linearLayout.startLayoutAnimation()
        } catch (e: Exception) {
            Log.e("SikantActivity", "Error applying animation: ${e.message}")
        }

        txtDisplay = findViewById(R.id.txtDisplay)
        val myText = intent.getStringExtra("myText") ?: "Welcome"
        txtDisplay.text = myText

        yourCardImageView = findViewById(R.id.your_card)
        guessCardImageView = findViewById(R.id.guess_card)
        highButton = findViewById(R.id.high_but)
        lowButton = findViewById(R.id.low_but)
        startButton = findViewById(R.id.start_but)
        resultTextView = findViewById(R.id.result_text)
        guessesTextView = findViewById(R.id.guesses)
        scoreTextView = findViewById(R.id.score)

        startButton.setOnClickListener {
            if (!gameStarted) {
                startGame()
                startButton.setImageResource(R.drawable.again_button_high)
                gameStarted = true
                enableGuessButtons(true)
            } else {
                resetGame()
                startGame()
            }
        }

        highButton.setOnClickListener { makeGuess(true) }
        lowButton.setOnClickListener { makeGuess(false) }

        enableGuessButtons(false)
    }

    private fun startGame() {
        currentCardValue = getRandomCardValue()
        updateYourCardImage(currentCardValue)
        guessCardImageView.setImageResource(R.drawable.guess_card)
        nextCardValue = getRandomCardValue()
        resultTextView.gravity = Gravity.CENTER
        resultTextView.text = "Game Start!"
    }

    private fun resetGame() {
        gameStarted = false
        guessCount = 5
        correctGuesses = 0
        resultTextView.text = "Press Start to play again."
        guessCardImageView.setImageResource(R.drawable.guess_card)
        yourCardImageView.setImageResource(R.drawable.blank)
        startButton.setImageResource(R.drawable.start_button_high)
        enableGuessButtons(false)
        enableStartButton(true)
        guessesTextView.text = "Guess: $guessCount"
        scoreTextView.text = "Score: $correctGuesses"
    }

    private fun makeGuess(isHigh: Boolean) {
        updateGuessCardImage(nextCardValue)
        guessCount--
        guessesTextView.text = "Guess: $guessCount"

        if (isHigh == (nextCardValue > currentCardValue)) {
            correctGuesses++
            scoreTextView.text = "Score: $correctGuesses"
            resultTextView.text = "You are Correct!"
        } else if (nextCardValue == currentCardValue) {
            resultTextView.text = "It's a Tie!"
        } else {
            resultTextView.text = "You are Wrong!"
        }

        if (guessCount == 0) {
            endGame()
        } else {
            enableGuessButtons(false)
            enableStartButton(false)
            Handler().postDelayed({
                currentCardValue = nextCardValue
                nextCardValue = getRandomCardValue()
                guessCardImageView.setImageResource(R.drawable.guess_card)
                resultTextView.text = "Make your next guess!"
                enableGuessButtons(true)
                enableStartButton(true)
                updateYourCardImage(currentCardValue)
            }, 2000)
        }
    }


    private fun endGame() {
        resultTextView.text = "You Made \n$correctGuesses Correct Guesses!"
        enableGuessButtons(false)
        enableStartButton(true)
    }

    private fun getRandomCardValue(): Int = cardImages.indices.random()

    private fun updateYourCardImage(cardValueIndex: Int) {
        yourCardImageView.setImageResource(cardImages[cardValueIndex])
    }

    private fun updateGuessCardImage(cardValueIndex: Int) {
        guessCardImageView.setImageResource(cardImages[cardValueIndex])
    }

    private fun enableStartButton(enable: Boolean){
        startButton.isEnabled = enable
        val alphaValue = if (enable) 1.0f else 0.5f
        startButton.alpha = alphaValue
    }

    private fun enableGuessButtons(enable: Boolean) {
        highButton.isEnabled = enable
        lowButton.isEnabled = enable
        val alphaValue = if (enable) 1.0f else 0.5f
        highButton.alpha = alphaValue
        lowButton.alpha = alphaValue
    }
}
