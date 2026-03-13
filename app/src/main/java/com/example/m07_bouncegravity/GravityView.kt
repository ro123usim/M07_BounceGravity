package com.example.m07_bouncegravity

import android.content.Context
import android.graphics.*
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.util.Log
import android.view.MotionEvent
import android.view.View

class GravityView(context: Context) : View(context), SensorEventListener {

    private var ballX = 300f
    private var ballY = 300f
    private var radius = 50f

    private var velocityX = 0f
    private var velocityY = 0f

    private var isTouching = false

    private val paint = Paint()
    private val trailPath = Path()

    private val sensorManager =
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager

    private val gravitySensor =
        sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

    init {

        paint.color = Color.RED
        paint.style = Paint.Style.FILL

        sensorManager.registerListener(
            this,
            gravitySensor,
            SensorManager.SENSOR_DELAY_GAME
        )
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        ballX += velocityX
        ballY += velocityY

        // bounce off screen edges
        if (ballX < radius || ballX > width - radius) {
            velocityX *= -1
        }

        if (ballY < radius || ballY > height - radius) {
            velocityY *= -1
        }

        canvas.drawPath(trailPath, paint)
        canvas.drawCircle(ballX, ballY, radius, paint)

        invalidate()
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {

        when (event.action) {

            MotionEvent.ACTION_DOWN -> {

                isTouching = true

                ballX = event.x
                ballY = event.y

                velocityX = 0f
                velocityY = 0f

                trailPath.moveTo(event.x, event.y)

                Log.d("TOUCH", "Touch start at: ${event.x}, ${event.y}")
            }

            MotionEvent.ACTION_MOVE -> {

                ballX = event.x
                ballY = event.y

                trailPath.lineTo(event.x, event.y)

                Log.d("TOUCH", "Dragging cursor")
            }

            MotionEvent.ACTION_UP -> {
                isTouching = false
            }

        }

        return true
    }

    override fun onSensorChanged(event: SensorEvent) {

        if (!isTouching) {

            val x = event.values[0]
            val y = event.values[1]

            velocityX = -x
            velocityY = y

            Log.d("GRAVITY_SENSOR", "X: $x   Y: $y")
        }
    }
    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}