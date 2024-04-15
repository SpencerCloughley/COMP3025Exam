package ca.lakeheadu.finalexam

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ca.lakeheadu.finalexam.databinding.CustomCellBinding

class RecyclerAdapter(private var dataSet: List<Data>) :
    RecyclerView.Adapter<RecyclerAdapter.ViewHolder>()
{
        var onBMIClick:((Data)->Unit)? = null
    class ViewHolder(val binding: CustomCellBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): ViewHolder
    {
        // Inflate the layout with view binding
        val binding =
            CustomCellBinding.inflate(LayoutInflater.from(viewGroup.context), viewGroup, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, position: Int)
    {
        //Prints out data from db
        viewHolder.binding.weightOutput.text = "Weight: " + dataSet[position].weight
        viewHolder.binding.bmiOutputDetail.text = "BMI: " + dataSet[position].bmi
        viewHolder.binding.dateOutput.text = dataSet[position].date

        //Sets on click listener for each item
        viewHolder.binding.root.setOnClickListener{
            onBMIClick?.invoke(dataSet[position])
        }
    }

    override fun getItemCount() = dataSet.size
}