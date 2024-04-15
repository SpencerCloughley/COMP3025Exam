package ca.lakeheadu.finalexam

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.toObject

/**
 * DataManager Singleton
 */
class DataManager private constructor() {
    private val db = FirebaseFirestore.getInstance();
    private val collectionRef = db.collection("tasks");

    fun getTasks(onComplete: (List<Data>) -> Unit) {
        collectionRef.get().addOnSuccessListener { result ->
            val bmis = result.mapNotNull { it.toObject<Data>() }
            onComplete(bmis)
        }.addOnFailureListener {
            onComplete(emptyList())
        }
    }

    fun addTask(bmi: Data, onComplete: (Boolean) -> Unit) {
        collectionRef.add(bmi).addOnSuccessListener { onComplete(true) }
            .addOnFailureListener { onComplete(false) }
    }
}