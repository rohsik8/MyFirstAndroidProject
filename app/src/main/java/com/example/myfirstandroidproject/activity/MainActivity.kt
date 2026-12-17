package com.example.myfirstandroidproject.activity

import android.content.SharedPreferences
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myfirstandroidproject.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private val TAG = "MainActivity:"
    private lateinit var sharedPreferences: SharedPreferences
    lateinit  var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        sharedPreferences = getSharedPreferences("MyPrefs", MODE_PRIVATE)
        val emailSharePreference = sharedPreferences.getString("email", "")
       // binding?.txtText?.text = email


       // val email = intent.getStringExtra("email")
        binding.txtText.text = emailSharePreference

        binding.btnClick.setOnClickListener {
            binding.txtText.text = "Clicked"
        }
        main()
    }

    fun main() {

        // Variables
        val name = "Android"       // String
        val surname = "Kotlin"     // String
        var number = 25            // Int
        val double = 25.5          // Double
        val float = 25.5f          // Float

        // String concatenation
        val concate = name + " " + surname

        number = 26

        // Conditions
        if (number < 27) {
            println("Hello $name")
            println("Hello $number")
        } else if (number > 27) {
            println("Hello $double")
            println("Hello $float")
        } else if (number == 27) {
            println("Hello $concate")
        }

        // Loops
        for (i in 1..10) {
            println(TAG +"loop"+ +i)
        }
        add(2,3)

        val user = User("John", 30)
        println("UserClass:"+ user.name)
        println("UserClass:"+ user.age)
    }

    //add function
    fun add(a:Int, b:Int){
        println("FunAdd:" + (a+b))
    }

    //class
    data class User(val name: String, val age: Int)

}