package com.aso.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(24, 35, 24, 24)
        root.setBackgroundColor(Color.rgb(15, 15, 15))

        fun text(value: String, size: Float, color: Int) {
            val t = TextView(this)
            t.text = value
            t.textSize = size
            t.setTextColor(color)
            t.gravity = Gravity.CENTER
            t.setPadding(8, 15, 8, 15)
            root.addView(t)
        }

        val gold = Color.rgb(218, 174, 76)

        text("آســو", 38f, gold)
        text("هر خرید، یک فرصت؛ هر فروش، یک شروع", 16f, Color.WHITE)

        val search = EditText(this)
        search.hint = "جستجوی کالا و خدمات..."
        search.setSingleLine(true)
        search.setTextColor(Color.WHITE)
        search.setHintTextColor(Color.LTGRAY)
        root.addView(search)

        text("دسته‌بندی آگهی‌ها", 22f, gold)

        val categories = listOf(
            "خودرو و موتورسیکلت",
            "املاک",
            "لوازم دیجیتال",
            "خانه و آشپزخانه",
            "وسایل شخصی",
            "خدمات"
        )

        categories.forEach {
            val b = Button(this)
            b.text = it
            b.setTextColor(gold)
            b.setBackgroundColor(Color.rgb(35, 35, 35))
            root.addView(b)
        }

        val post = Button(this)
        post.text = "+ ثبت آگهی"
        post.setTextColor(Color.BLACK)
        post.setBackgroundColor(gold)
        root.addView(post)

        setContentView(root)
    }
}
