import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import com.hidev.kmptemplate.android.R
import java.io.File
import java.util.Objects

class ComposeFileProvider : FileProvider(
    R.xml.path_provider
) {
    companion object {
        fun getImageUri(context: Context): Uri {
            val directory = File(context.cacheDir, "camera_images")
            directory.mkdirs() // Ensure the directory exists
            val tempFile = File.createTempFile("picture_", ".jpg", directory)
            val authority = "${context.packageName}.provider"
            return FileProvider.getUriForFile(context, authority, tempFile)
        }
    }
}