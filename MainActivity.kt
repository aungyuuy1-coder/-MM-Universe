package com.mmuniverse.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val bg = Color.rgb(12, 15, 28)
    private val panel = Color.rgb(25, 30, 49)
    private val accent = Color.rgb(91, 190, 255)
    private var isTeamDemo = false
    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun base(title: String): LinearLayout {
        val outer = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(22, 28, 22, 24)
        }
        val heading = TextView(this).apply {
            text = title
            textSize = 26f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
        }
        outer.addView(heading)
        val scroll = ScrollView(this)
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, 18, 0, 12)
        }
        scroll.addView(content)
        outer.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        return outer
    }

    private fun text(value: String, size: Float = 15f, color: Int = Color.LTGRAY): TextView =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            setPadding(0, 8, 0, 8)
        }

    private fun card(title: String, subtitle: String) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(panel)
            setPadding(16, 12, 16, 12)
        }
        box.addView(text(title, 17f, Color.WHITE))
        box.addView(text(subtitle, 13f))
        val lp = LinearLayout.LayoutParams(-1, -2)
        lp.bottomMargin = 12
        content.addView(box, lp)
    }

    private fun action(label: String, onClick: () -> Unit) {
        val b = Button(this).apply {
            text = label
            isAllCaps = false
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(45, 89, 135))
            setOnClickListener { onClick() }
        }
        val lp = LinearLayout.LayoutParams(-1, -2)
        lp.bottomMargin = 8
        content.addView(b, lp)
    }

    private fun showHome() {
        val root = base("MM Universe")
        content.addView(text("YOUR OWN DIGITAL WORLD", 12f, accent))
        card("Welcome, Member", "ဒီ App က စတင်အသုံးပြုနိုင်တဲ့ Demo ဖြစ်ပါတယ်။")
        card("🪙  1,000 Coins", "Demo balance • ငွေသားတန်ဖိုးမရှိသော virtual points")
        card("⭐ Level 1", "XP: 0 / 100")
        card("Daily Mission", "နေ့စဉ်ဝင်ရောက်ပြီး Mission များကို ကြည့်ရှုပါ။")
        action("My Profile") { showProfile() }
        action("Missions & Rewards") { showMissions() }
        action("Community") { showInfo("Community", "Community feature ကို နောက်အဆင့်မှာ Backend နဲ့ချိတ်ဆက်ပါမယ်။") }
        action(if (isTeamDemo) "Developer Control (Demo Team)" else "Developer Control (Demo အဖြစ်ကြည့်ရန်)") {
            isTeamDemo = !isTeamDemo
            if (isTeamDemo) showAdmin() else showHome()
        }
        action("Refresh Home") { showHome() }
        setContentView(root)
    }

    private fun showProfile() {
        val root = base("My Profile")
        content.addView(text("Member profile (local demo)", 14f, accent))
        card("Username", "Demo Member")
        card("Level", "1")
        card("Coins", "1,000")
        action("Back to Home") { showHome() }
        setContentView(root)
    }

    private fun showMissions() {
        val root = base("Missions & Rewards")
        card("Daily Check-in", "Demo mission • Reward: 25 points")
        card("Community Participation", "Community မှာ ကောင်းမွန်စွာ ပါဝင်ပါ။")
        card("Weekly Challenge", "နောက်ပိုင်း Backend ချိတ်ဆက်ပြီး အလိုအလျောက်တွက်ချက်မယ်။")
        action("Back to Home") { showHome() }
        setContentView(root)
    }

    private fun showAdmin() {
        val root = base("Developer Control")
        content.addView(text("TEAM DEMO MODE — အစမ်း UI သာဖြစ်သည်", 13f, accent))
        card("Member Management", "Account status စီမံခန့်ခွဲမှု UI")
        card("Virtual Coin Settings", "Coin ပမာဏနှင့် Reward များ စီမံခန့်ခွဲမှု UI")
        card("Announcements", "Member များထံ ကြေညာချက်ပို့ရန် UI")
        card("App Settings", "Maintenance နှင့် Feature settings UI")
        card("Audit Log", "Developer လုပ်ဆောင်ချက်မှတ်တမ်း UI")
        content.addView(text("လုံခြုံရေးသတိပေးချက်: ဒီ Demo မှာ Login, Server Database နဲ့ Role Permission မပါသေးပါ။ ခလုတ်က Team အဖြစ် အတုကြည့်ရန်သာ ဖြစ်ပြီး အမှန်တကယ် Admin Access မဟုတ်ပါ။", 13f, Color.YELLOW))
        action("Exit Team Demo") { isTeamDemo = false; showHome() }
        setContentView(root)
    }

    private fun showInfo(title: String, message: String) {
        val root = base(title)
        content.addView(text(message))
        action("Back to Home") { showHome() }
        setContentView(root)
    }
}
