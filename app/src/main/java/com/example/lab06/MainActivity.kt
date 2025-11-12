package com.example.lab06

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.transition.TransitionManager
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.constraintlayout.widget.ConstraintSet
import androidx.constraintlayout.widget.Group

class MainActivity : AppCompatActivity() {

    private lateinit var rootLayout: ConstraintLayout
    private lateinit var imagePlanet: ImageView
    private lateinit var imageMoon: ImageView
    private lateinit var buttonRotateAxis: Button
    private lateinit var buttonOrbit: Button
    private lateinit var buttonGroup: Group
    private lateinit var infoText: TextView

    private var currentAngle = 45f
    private var currentRadius = 120

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rootLayout = findViewById(R.id.root_constraint_layout)
        imagePlanet = findViewById(R.id.image_planet)
        imageMoon = findViewById(R.id.image_moon)
        buttonRotateAxis = findViewById(R.id.button_rotate_axis)
        buttonOrbit = findViewById(R.id.button_orbit)
        buttonGroup = findViewById(R.id.button_group)
        infoText = findViewById(R.id.info_text)

        buttonRotateAxis.setOnClickListener {
            imagePlanet.animate()
                .rotationBy(360f)
                .setDuration(1000)
                .start()
        }

        buttonOrbit.setOnClickListener {
            TransitionManager.beginDelayedTransition(rootLayout)

            val constraintSet = ConstraintSet()
            constraintSet.clone(rootLayout)

            currentAngle += 30f
            currentRadius += 5
            if (currentAngle > 360) currentAngle = 0f
            if (currentRadius > 200) currentRadius = 120

            constraintSet.constrainCircle(
                R.id.image_moon,
                R.id.image_planet,
                currentRadius,
                currentAngle
            )

            constraintSet.applyTo(rootLayout)
        }

        infoText.setOnClickListener {
            if (buttonGroup.visibility == View.VISIBLE) {
                buttonGroup.visibility = View.GONE
            } else {
                buttonGroup.visibility = View.VISIBLE
            }
        }
    }
}