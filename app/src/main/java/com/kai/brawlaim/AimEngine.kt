package com.kai.brawlaim
import android.graphics.Bitmap
import org.opencv.android.Utils
import org.opencv.core.*
import org.opencv.imgproc.Imgproc

object AimEngine {
    init { System.loadLibrary("opencv_java4") }

    fun findEnemy(bmp: Bitmap): IntArray? {
        val rgba = Mat(); Utils.bitmapToMat(bmp, rgba)
        val rgb = Mat(); Imgproc.cvtColor(rgba, rgb, Imgproc.COLOR_RGBA2RGB)
        val hsv = Mat(); Imgproc.cvtColor(rgb, hsv, Imgproc.COLOR_RGB2HSV)

        val m1 = Mat(); val m2 = Mat(); val mask = Mat()
        Core.inRange(hsv, Scalar(0.0, 120.0, 100.0), Scalar(10.0, 255.0, 255.0), m1)
        Core.inRange(hsv, Scalar(170.0, 120.0, 100.0), Scalar(180.0, 255.0, 255.0), m2)
        Core.bitwise_or(m1, m2, mask)

        val contours = ArrayList<MatOfPoint>()
        Imgproc.findContours(mask, contours, Mat(), Imgproc.RETR_EXTERNAL, Imgproc.CHAIN_APPROX_SIMPLE)

        var best: Rect? = null
        for (c in contours) {
            val r = Imgproc.boundingRect(c)
            if (r.width > 20 && r.height < 15 && r.height > 2) {
                if (best == null || r.width > best!!.width) best = r
            }
        }
        val b = best ?: return null
        return intArrayOf(b.x + b.width / 2, b.y + b.height + 25)
    }
}
