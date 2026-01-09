import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Base64
import java.io.ByteArrayOutputStream

class ConvertImage {

    companion object {

        fun convertToString(bitmap: Bitmap): String? {

            // 1️⃣ Scale image FIRST
            val scaledBitmap = Bitmap.createScaledBitmap(
                bitmap,
                800,
                (bitmap.height * 800) / bitmap.width,
                true
            )

            // 2️⃣ Compress properly
            val stream = ByteArrayOutputStream()
            val success = scaledBitmap.compress(
                Bitmap.CompressFormat.JPEG,
                60, // 🔥 huge size reduction
                stream
            )

            if (!success) return null

            val byteArray = stream.toByteArray()
            return Base64.encodeToString(byteArray, Base64.DEFAULT)
        }

        fun convertToBitmap(imageAsString: String): Bitmap {

            val bytes = Base64.decode(imageAsString, Base64.DEFAULT)

            val options = BitmapFactory.Options().apply {
                inSampleSize = 2                    // 🔥 critical
                inPreferredConfig = Bitmap.Config.RGB_565
            }

            return BitmapFactory.decodeByteArray(bytes, 0, bytes.size, options)
        }
    }
}
