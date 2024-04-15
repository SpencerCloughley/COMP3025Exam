package ca.lakeheadu.finalexam

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.LinearLayoutManager
import ca.lakeheadu.finalexam.databinding.ActivityDetailBinding
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.toObject
import ca.lakeheadu.finalexam.databinding.editWeightBinding
/**
 * File Name: BMI Calculator
 * Author Name: Spencer Cloughley
 * Student ID: 1178551
 * Date: April 15th 2024
 * Description: An app to calculate the user's BMI
 * Version: 1.0 Final exam functionality
 */
class DetailActivity : AppCompatActivity()
{
    private val db = FirebaseFirestore.getInstance();
    private val collectionRef = db.collection("BMIs");
    private lateinit var binding: ActivityDetailBinding
    private lateinit var editWeight: editWeightBinding
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        // View Binding setup for Detail Activity
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        getBMIs{bmis->
            val recyclerAdapter = RecyclerAdapter(bmis)
            binding.RecyclerView.apply {
                layoutManager = LinearLayoutManager(context)
                adapter = recyclerAdapter
            }
        }
        // TODO - You should probably replace this
        // Back Button - created for debugging purposes only
        binding.backButton.setOnClickListener {
            finish()
        }

    }
    fun getBMIs(onComplete: (List<Data>)->Unit){
        collectionRef.get().addOnSuccessListener {result->
            val bmis = result.mapNotNull{it.toObject<Data>()}
            onComplete(bmis)
        }.addOnFailureListener {
            onComplete(emptyList())
        }
    }


    private fun showEditDialog(){
        val dialogTitle = "Edit Task"
        val positiveButtonTitle = "Confirm"
        val builder = AlertDialog.Builder(this)
        editWeight = editWeightBinding.inflate(layoutInflater)

        builder.setTitle(dialogTitle)
        builder.setView(editWeightBinding.root)

        builder.setPositiveButton(positiveButtonTitle) { dialog, _ ->
            dialog.dismiss()

        }
        builder.create().show()
    }
}