package com.example.zd3_1_km

import android.app.Activity
import android.os.Bundle

/**
 * Главная активность приложения для Android TV.
 *
 * Для телевизора активность наследуется от обычной [Activity], а не от
 * AppCompatActivity: на TV нет сенсорного ввода и не нужен тулбар/экшен-бар.
 */
class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}
