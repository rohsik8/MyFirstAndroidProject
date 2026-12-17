package com.example.myfirstandroidproject.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myfirstandroidproject.adapter.ContactAdapter
import com.example.myfirstandroidproject.databinding.ActivityContactBinding
import com.example.myfirstandroidproject.models.Contact

class ContactActivity : AppCompatActivity() {

    val TAG = "ContactActivity"
   private lateinit var  binding: ActivityContactBinding
   private lateinit var contactAdapter: ContactAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityContactBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val contacts = listOf(
            Contact("John Doe", "123-456-7890"),
            Contact("John Doe", "123-456-7890"),
            Contact("John Doe", "123-456-7890"),
            Contact("John Doe", "123-456-7890"))

       // binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = ContactAdapter(contacts)
    }



}