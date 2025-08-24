package com.example.final_hi_low

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.animation.AnimationUtils
import android.view.animation.LayoutAnimationController
import android.widget.EditText
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class FirstPage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_first_page)

        try {
            val animation = AnimationUtils.loadAnimation(this, R.anim.page_anim)
            val controller = LayoutAnimationController(animation)

            val linearLayout = findViewById<LinearLayout>(R.id.first_page)
            linearLayout.layoutAnimation = controller
            linearLayout.startLayoutAnimation()
        } catch (e: Exception) {
            Log.e("ThirdPageActivity", "Error applying animation: ${e.message}")
        }

        val btnMore: ImageButton = findViewById(R.id.button)
        val editInput: EditText = findViewById(R.id.editInput)
        val btnInstruction: ImageButton = findViewById(R.id.instruction_button)

        editInput.setHintTextColor(ContextCompat.getColor(this, R.color.white))

        editInput.setOnClickListener {
            editInput.hint = ""
        }

        btnInstruction.setOnClickListener {
            val instructionIntent = Intent(this, InstructionPage::class.java)
            startActivity(instructionIntent)
        }

        btnMore.setOnClickListener {
            val myText = editInput.text.toString()
            val sikantIntent = Intent(this, Sikant::class.java)
            sikantIntent.putExtra("myText", myText)
            startActivity(sikantIntent)
        }
    }
}