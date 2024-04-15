package ca.lakeheadu.finalexam

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import ca.lakeheadu.finalexam.databinding.ActivityMainBinding
import com.google.firebase.firestore.FirebaseFirestore
import java.util.Date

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


        //Submit button to calculate BMI
        binding.submitButton.setOnClickListener {
            //Take all information from fields
            val name = binding.nameInput.text.toString()
            val age = binding.ageInput.text.toString()
            val height = binding.heightInput.text.toString()
            var doubleHeight = height.toDouble()
            doubleHeight = doubleHeight/100
            val weight = Integer.parseInt(binding.weightInput.text.toString())
            val date = Date()

            val db = FirebaseFirestore.getInstance()
            val collectionRef = db.collection("BMIs")


            //Test for imperial vs metric
            val imperial = binding.imperial.isChecked
            val metric = binding.metric.isChecked
            //Calculate BMI
            var BMI = 0.0
            if(imperial){
                BMI = ((weight*703)/(doubleHeight*doubleHeight))
            }
            else if(metric){
                BMI = (weight/(doubleHeight*doubleHeight))
            }

            //Output BMI to user
            BMI = Math.round(BMI * 100.0) / 100.0
            binding.bmiOutput.text=BMI.toString()

            //Ensure all data has been entered
            if(name!="" && age!="" && weight.toString()!="" && height!="") {
                //Save new BMI to DB
                val newBMI = Data(weight.toString(), height, BMI.toString(), name, age,date.toString())
                collectionRef.add(newBMI).addOnSuccessListener { Log.i("Testing", "Success") }
                    .addOnFailureListener { Log.i("Testing", "Failure") }
            }

        }

        //Reset button to reset fields
        binding.resetButton.setOnClickListener {
            binding.ageInput.text.clear()
            binding.nameInput.text.clear()
            binding.heightInput.text.clear()
            binding.weightInput.text.clear()
            binding.bmiOutput.text="0.0"
        }

        // TODO - You should probably replace this
        // Next Button - created for debugging purposes only
        binding.nextButton.setOnClickListener {
            //Switch to details view
            val intent = Intent(this, DetailActivity::class.java)
            startActivity(intent)
        }
    }
}