package com.gb27.redclient

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ScrollView
import android.widget.Switch

class MainActivity : Activity() {

    private val bg = Color.rgb(5, 5, 5)
    private val red = Color.rgb(150, 25, 25)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 35, 24, 20)
            setBackgroundColor(bg)
        }

        val title = TextView(this).apply {
            text = "GB27 RED CLIENT"
            textSize = 25f
            setTextColor(white)
            gravity = Gravity.CENTER
        }

        root.addView(title)

        val subtitle = TextView(this).apply {
            text = "PREMIUM GAME INTERFACE"
            textSize = 11f
            setTextColor(red)
            gravity = Gravity.CENTER
            setPadding(0, 10, 0, 25)
        }

        root.addView(subtitle)

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val sections = mapOf(
            "VISUALS" to listOf(
                "Player Highlight",
                "Player Names",
                "Player Box",
                "Distance",
                "Health Bar"
            ),
            "MOVEMENT" to listOf(
                "Fly",
                "Fly Speed"
            ),
            "AIM" to listOf(
                "FOV Circle",
                "Target Highlight"
            ),
            "SETTINGS" to listOf(
                "Animations"
            )
        )

        sections.forEach { (section, items) ->

            val heading = TextView(this).apply {
                text = section
                textSize = 16f
                setTextColor(red)
                setPadding(0, 18, 0, 10)
            }

            content.addView(heading)

            items.forEach { item ->

                val row = LinearLayout(this).apply {
                    orientation = LinearLayout.HORIZONTAL
                    gravity = Gravity.CENTER_VERTICAL
                    setPadding(15, 15, 15, 15)
                    setBackgroundColor(Color.rgb(20, 10, 10))
                }

                val label = TextView(this).apply {
                    text = item
                    textSize = 14f
                    setTextColor(white)
                    layoutParams = LinearLayout.LayoutParams(
                        0,
                        -2,
                        1f
                    )
                }

                val toggle = Switch(this).apply {
                    buttonTintList = null
                }

                row.addView(label)
                row.addView(toggle)

                val params = LinearLayout.LayoutParams(
                    -1,
                    -2
                )

                params.bottomMargin = 8

                content.addView(row, params)
            }
        }

        scroll.addView(content)

        root.addView(
            scroll,
            LinearLayout.LayoutParams(-1, 0, 1f)
        )

        setContentView(root)
    }
}
