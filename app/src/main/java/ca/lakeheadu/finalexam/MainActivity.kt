package ca.lakeheadu.finalexam

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import ca.lakeheadu.finalexam.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity()
{
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        // View Binding setup for Main Activity
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //Conversion between imperial and metric on radio button switch


        binding.submitButton.setOnClickListener {
            //Take all information from fields
            val name = binding.nameInput.text
            val age = binding.ageInput.text
            val height = binding.heightInput.text
            val weight = binding.weightInput.text
            //Test for imperial vs metric


            //Calculate BMI

            //Output BMI to user

        }

        // TODO - You should probably replace this
        // Next Button - created for debugging purposes only
        binding.nextButton.setOnClickListener {
            //Take all information from fields

            //Save info to database

            //Switch to details view
            val intent = Intent(this, DetailActivity::class.java)
            startActivity(intent)
        }
    }
}