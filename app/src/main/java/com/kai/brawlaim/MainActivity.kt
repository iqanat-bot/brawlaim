package com.kai.brawlaim

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(s: Bundle?) {
        super.onCreate(s)
        val ll = LinearLayout(this).apply { 
            orientation = LinearLayout.VERTICAL
            setPadding(48, 200, 48, 48) 
        }
        val title = TextView(this).apply { 
            text = "BrawlAim запущен!" 
            textSize = 22f 
        }
        val btnAcc = Button(this).apply { 
            text = "1. Включить Accessibility" 
        }
        val btnGame = Button(this).apply { 
            text = "2. Запустить Brawl Stars" 
        }
        
        ll.addView(title)
        ll.addView(btnAcc)
        ll.addView(btnGame)
        setContentView(ll)
        
        btnAcc.setOnClickListener { 
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) 
        }
        btnGame.setOnClickListener {
            val i = packageManager.getLaunchIntentForPackage("com.supercell.brawlstars")
            if (i != null) startActivity(i)
        }
    }
}
