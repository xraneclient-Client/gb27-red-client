
package com.gb27.redclient

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Switch

class MainActivity : Activity() {

    private val background = Color.rgb(7, 7, 7)
    private val red = Color.rgb(155, 25, 25)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 35, 24, 20)
            setBackgroundColor(background)
        }

        val title = TextView(this).apply {
            text = "GB27 RED CLIENT"
            textSize = 25f
            setTextColor(white)
            gravity = Gravity.CENTER
        }
        root.addView(title)

        val subtitle = TextView(this).apply {
            text = "STANDALONE DEMO INTERFACE"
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

        val sections = linkedMapOf(
            "VISUALS — DEMO" to listOf(
                "NPC Highlight",
                "Player Names Demo",
                "Distance Display",
                "Health Bar Demo"
            ),
            "MOVEMENT — TEST SCENE" to listOf(
                "Fly Demo",
                "Movement Effects"
            ),
            "AIM — VISUAL DEMO" to listOf(
                "FOV Circle",
                "Target Marker"
            ),
            "SETTINGS" to listOf(
                "Animations",
                "Dark Theme"
            )
        )

        sections.forEach { (section, items) ->

            val heading = TextView(this).apply {
                text = section
                textSize = 15f
                setTextColor(red)
                setPadding(0, 22, 0, 12)
            }
            content.addView(heading)

            items.forEach { item ->

                val row = LinearLayout(this).apply {
                    orientation = LinearLayout.HORIZONTAL
                    gravity = Gravity.CENTER_VERTICAL
                    setPadding(15, 15, 15, 15)
                    setBackgroundColor(Color.rgb(22, 13, 13))
                }

                val label = TextView(this).apply {
                    text = item
                    textSize = 14f
                    setTextColor(white)
                    layoutParams = LinearLayout.LayoutParams(
                        0, -2, 1f
                    )
                }

                val toggle = Switch(this)

                row.addView(label)
                row.addView(toggle)

                val params = LinearLayout.LayoutParams(
                    -1, -2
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
