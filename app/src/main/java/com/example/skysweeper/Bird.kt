package com.example.skysweeper

import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Rect

class Bird(res: Resources) {

    var speed = 20
    var wasShot = true
    var x = 0
    var y: Int
    var width: Int
    var height: Int
    private var birdCounter = 1
    private var bird1: Bitmap
    private var bird2: Bitmap
    private var bird3: Bitmap
    private var bird4: Bitmap

    init {
        bird1 = BitmapFactory.decodeResource(res, R.drawable.bird1)
        bird2 = BitmapFactory.decodeResource(res, R.drawable.bird2)
        bird3 = BitmapFactory.decodeResource(res, R.drawable.bird3)
        bird4 = BitmapFactory.decodeResource(res, R.drawable.bird4)

        width = bird1.width
        height = bird1.height

        width /= 6
        height /= 6

        width = (width * GameView.screenRatioX).toInt()
        height = (height * GameView.screenRatioY).toInt()

        bird1 = Bitmap.createScaledBitmap(bird1, width, height, false)
        bird2 = Bitmap.createScaledBitmap(bird2, width, height, false)
        bird3 = Bitmap.createScaledBitmap(bird3, width, height, false)
        bird4 = Bitmap.createScaledBitmap(bird4, width, height, false)

        y = -height
    }

    fun getBird(): Bitmap {
        return when (birdCounter) {
            1 -> {
                birdCounter++
                bird1
            }
            2 -> {
                birdCounter++
                bird2
            }
            3 -> {
                birdCounter++
                bird3
            }
            else -> {
                birdCounter = 1
                bird4
            }
        }
    }

    fun getCollisionShape(): Rect {
        return Rect(x, y, x + width, y + height)
    }
}
