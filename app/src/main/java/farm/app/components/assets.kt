package farm.app.components

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageDecoder
import android.os.Build
import android.util.Base64
import java.nio.ByteBuffer

object NativeAssets {

    init {
        System.loadLibrary("Farm")
    }

    private external fun getAssetNative(assetId: Int): ByteArray

    const val GOOGLE_IMAGE = 1
    const val POISON_IMAGE = 2
    const val TELEGRAM_IMAGE = 3


    /** Fetches asset bytes */
    private fun fetchAssetBytes(assetId: Int): ByteArray = getAssetNative(assetId)

    /** Decodes a Base64 byte array to Bitmap */
    private fun decodeBase64Bitmap(base64Bytes: ByteArray): Bitmap? {
        if (base64Bytes.isEmpty()) return null
        return try {
            val decodedBytes = Base64.decode(String(base64Bytes), Base64.DEFAULT)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                val source = ImageDecoder.createSource(ByteBuffer.wrap(decodedBytes))
                ImageDecoder.decodeBitmap(source)
            } else {
                BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.size)
            }
        } catch (e: Exception) {
            null
        }
    }

    private fun decodeBase64Audio(base64Bytes: ByteArray): ByteArray? {
        if (base64Bytes.isEmpty()) return null
        return try {
            Base64.decode(String(base64Bytes), Base64.DEFAULT)
        } catch (e: Exception) {
            null
        }
    }


    fun getGoogleImageBitmap(): Bitmap? =
        decodeBase64Bitmap(fetchAssetBytes(GOOGLE_IMAGE))
    fun getPoisonImageBitmap(): Bitmap? =
        decodeBase64Bitmap(fetchAssetBytes(POISON_IMAGE))

    fun getTelegramImageBitmap(): Bitmap? =
        decodeBase64Bitmap(fetchAssetBytes(TELEGRAM_IMAGE))

}
