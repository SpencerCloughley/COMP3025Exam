package ca.lakeheadu.finalexam

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.toObject

/**
 * DataManager Singleton
 */
class DataManager {
    private val db = FirebaseFirestore.getInstance();
    private val collectionRef = db.collection("BMIs");

    fun getBMIs(onComplete: (List<Data>) -> Unit) {
        collectionRef.get().addOnSuccessListener { result ->
            val bmis = result.mapNotNull { it.toObject<Data>() }
            onComplete(bmis)
        }.addOnFailureListener {
            onComplete(emptyList())
        }
    }

    fun addBMI(bmi: Data, onComplete: (Boolean) -> Unit) {
        collectionRef.add(bmi).addOnSuccessListener { onComplete(true) }
            .addOnFailureListener { onComplete(false) }
    }


}