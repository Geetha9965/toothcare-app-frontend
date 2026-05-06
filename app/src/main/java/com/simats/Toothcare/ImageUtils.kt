package com.simats.Toothcare

import android.content.Context
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import android.util.Log

object ImageUtils {

    const val MAX_IMAGE_SIZE_MB = 10

    /**
     * Checks if the image at the given Uri is under the maximum size limit.
     */
    fun isImageSizeValid(context: Context, uri: Uri): Boolean {
        try {
            val cursor = context.contentResolver.query(uri, null, null, null, null)
            cursor?.use {
                if (it.moveToFirst()) {
                    val sizeIndex = it.getColumnIndex(android.provider.OpenableColumns.SIZE)
                    if (sizeIndex != -1) {
                        val sizeInBytes = it.getLong(sizeIndex)
                        val sizeInMb = sizeInBytes / (1024.0 * 1024.0)
                        return sizeInMb <= MAX_IMAGE_SIZE_MB
                    }
                }
            }
            
            // Fallback for file uris or when cursor fails
            context.contentResolver.openFileDescriptor(uri, "r")?.use { pfd ->
                val sizeInBytes = pfd.statSize
                val sizeInMb = sizeInBytes / (1024.0 * 1024.0)
                return sizeInMb <= MAX_IMAGE_SIZE_MB
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return false // If we can't verify, we might reject it, or you could change to return true
    }

    /**
     * Analyzes the brightness of an image and returns a status.
     * Returns:
     * 0 -> OK
     * 1 -> Too Dark
     * 2 -> Too Bright
     * -1 -> Error analyzing
     */
    fun analyzeBrightness(context: Context, uri: Uri): Int {
        try {
            val bitmap = getBitmapFromUri(context, uri) ?: return -1
            
            // Scale down for faster pixel processing
            val scaledBitmap = Bitmap.createScaledBitmap(bitmap, 100, 100, false)
            
            var totalLuminance = 0L
            val width = scaledBitmap.width
            val height = scaledBitmap.height
            val pixels = IntArray(width * height)
            
            scaledBitmap.getPixels(pixels, 0, width, 0, 0, width, height)
            
            for (pixel in pixels) {
                // Extract RGB values
                val r = (pixel shr 16) and 0xFF
                val g = (pixel shr 8) and 0xFF
                val b = pixel and 0xFF
                
                // Calculate luminance standard formula
                val luminance = (0.299 * r + 0.587 * g + 0.114 * b).toInt()
                totalLuminance += luminance
            }
            
            scaledBitmap.recycle()
            if (bitmap != scaledBitmap) {
                bitmap.recycle()
            }
            
            val avgLuminance = totalLuminance / (width * height)
            
            Log.d("ImageUtils", "Average Luminance: $avgLuminance")
            
            return when {
                avgLuminance < 60 -> 1 // Too dark
                avgLuminance > 220 -> 2 // Too bright
                else -> 0 // OK
            }
            
        } catch (e: Exception) {
            e.printStackTrace()
            return -1
        }
    }

    fun getBitmapFromUri(context: Context, uri: Uri): Bitmap? {
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                val source = ImageDecoder.createSource(context.contentResolver, uri)
                ImageDecoder.decodeBitmap(source) { decoder, _, _ ->
                    decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE
                    decoder.isMutableRequired = true
                }
            } else {
                @Suppress("DEPRECATION")
                MediaStore.Images.Media.getBitmap(context.contentResolver, uri)
            }
        } catch (e: Exception) {
            null
        }
    }
}
