package com.example.myfirstandroidproject.activity

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myfirstandroidproject.activity.MainActivity
import com.example.myfirstandroidproject.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    val TAG = "LoginActivity"
    var  binding: ActivityLoginBinding? = null
    private lateinit var sharedPreferences: SharedPreferences //define
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding?.root)
        sharedPreferences = getSharedPreferences("MyPrefs", MODE_PRIVATE) //initialize

        binding?.btnLogin?.setOnClickListener {

            if(binding!!.etEmail.text!!.isEmpty()){
                binding?.etEmail!!.error = "Email is required"
            }else if(binding?.etPassword!!.text!!.isEmpty()){
                binding?.etPassword!!.error = "Password is required"
            }else{
                val intent = (Intent(this, MainActivity::class.java))
                intent.putExtra("email", binding?.etEmail!!.text.toString())
                startActivity(intent)

                //this will store the data in shared preferences
                val editor = sharedPreferences.edit()
                editor.putString("email", binding?.etEmail!!.text.toString())
                editor.apply()
            }

            //puExtra() -> send data
            //getStringExtra() -> receive data
            //getIntExtra() -> receive int data
            //getBooleanExtra() -> receive boolean data
            //startActiviy() -> start activity

        }

    }
}