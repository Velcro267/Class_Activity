package edu.temple.classactivity

import android.os.Bundle
import android.renderscript.ScriptGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isEmpty
import com.google.android.material.textfield.TextInputLayout


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val myButton = findViewById<Button>(R.id.button)
        val myTextView = findViewById<TextView>(R.id.textView)
        val myInput = findViewById<EditText>(R.id.textInputEditText)

       myButton.setOnClickListener {
           // myTextView.text = "You clicked the button!"
           if (myInput.text.isNotEmpty()){
               myTextView.text = "Hello, " + myInput.text + ". Welcome!"

           }else{
               myTextView.text = "Please enter your name."

           }
        }
    }
}