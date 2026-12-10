package com.example.pr12_5

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pr12_5.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.showButton.setOnClickListener {
            showFullName()
        }

        binding.clearButton.setOnClickListener {
            clearForm()
        }
    }

    private fun showFullName() {
        val firstName = binding.firstNameEditText.text.toString().trim()
        val lastName = binding.lastNameEditText.text.toString().trim()

        if (firstName.isBlank()) {
            binding.firstNameEditText.error = getString(R.string.error_first_name)
            return
        }

        if (lastName.isBlank()) {
            binding.lastNameEditText.error = getString(R.string.error_last_name)
            return
        }

        binding.resultTextView.text =
            getString(R.string.full_name_template, firstName, lastName)
    }

    private fun clearForm() {
        binding.firstNameEditText.text.clear()
        binding.lastNameEditText.text.clear()

        binding.firstNameEditText.error = null
        binding.lastNameEditText.error = null

        binding.resultTextView.setText(R.string.result_placeholder)
    }
}