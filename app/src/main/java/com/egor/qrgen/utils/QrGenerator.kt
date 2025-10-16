package com.egor.qrgen.utils

import android.graphics.Bitmap
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter
import java.util.EnumMap

object QrGenerator {
    fun generateQRCode(content: String, settings: com.egor.qrgen.QrSettings): Bitmap? {
        return try {
            val writer = QRCodeWriter()
            val hints = EnumMap<EncodeHintType, Any>(EncodeHintType::class.java)
            hints[EncodeHintType.CHARACTER_SET] = "UTF-8"
            hints[EncodeHintType.MARGIN] = 1

            // Фиксированный размер
            val size = 512
            val bitMatrix = writer.encode(content, BarcodeFormat.QR_CODE, size, size, hints)

            val width = bitMatrix.width
            val height = bitMatrix.height
            val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)

            for (x in 0 until width) {
                for (y in 0 until height) {
                    val pixelColor = if (bitMatrix[x, y]) settings.qrColor else settings.backgroundColor
                    bitmap.setPixel(x, y, pixelColor)
                }
            }
            bitmap
        } catch (e: Exception) {
            null
        }
    }
}