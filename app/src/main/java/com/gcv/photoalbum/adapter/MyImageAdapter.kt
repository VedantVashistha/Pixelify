import android.app.Activity
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.gcv.photoalbum.databinding.ImageItemBinding
import com.gcv.photoalbum.model.MyImages
import com.gcv.photoalbum.view.UpdateImageActivity

class MyImageAdapter(private val activity: Activity)
    : RecyclerView.Adapter<MyImageAdapter.MyViewHolder>() {

    private var imageList = listOf<MyImages>()

    class MyViewHolder(val binding: ImageItemBinding)
        : RecyclerView.ViewHolder(binding.root)

    fun setImage(list: List<MyImages>) {
        imageList = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = ImageItemBinding.inflate(
            LayoutInflater.from(parent.context), parent, false)
        return MyViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val item = imageList[position]

        holder.binding.textViewTitle.text = item.imageTitle
        holder.binding.textViewDescription.text = item.imageDescription

        // ✅ SAFE Base64 decode (already scaled)
        holder.binding.imageView.setImageBitmap(
            ConvertImage.convertToBitmap(item.imageAsString)
        )

        holder.binding.cardView.setOnClickListener {
            val intent = Intent(activity, UpdateImageActivity::class.java)
            intent.putExtra("Id", item.imageId)
            activity.startActivity(intent)
        }
    }

    override fun getItemCount() = imageList.size

    fun returnItemAtGivenPosition(position: Int) = imageList[position]
}
