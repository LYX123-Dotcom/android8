package com.example.android8

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.android8.model.City
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.BufferedReader
import java.io.InputStreamReader
import kotlin.concurrent.thread

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        setContentView(R.layout.activity_main)

        val listView = findViewById<ListView>(R.id.listView)
        val textViewCount = findViewById<TextView>(R.id.textView_count)
        val header = findViewById<View>(R.id.ll_header)
        ViewCompat.setOnApplyWindowInsetsListener(header) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(v.paddingLeft, bars.top + v.paddingTop, v.paddingRight, v.paddingBottom)
            insets
        }
        ViewCompat.setOnApplyWindowInsetsListener(listView) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(v.paddingLeft, v.paddingTop, v.paddingRight, bars.bottom)
            insets
        }

        thread {
            val str: String = readFileFromRaw(R.raw.citycode)
            val gson = Gson()
            val cityType = object : TypeToken<List<City>>() {}.type
            val cities: List<City> = gson.fromJson(str, cityType)
            val list = cities.filter { it.city_code != "" }

            runOnUiThread {
                val adapter = ArrayAdapter<City>(this, android.R.layout.simple_list_item_1, list)
                listView.adapter = adapter
                textViewCount.text = "共 ${list.size} 个城市，点击查看天气"
                listView.setOnItemClickListener { _, _, position, _ ->
                    val cityCode = list[position].city_code
                    val intent = Intent(this, Main2Activity::class.java)
                    intent.putExtra("city_code", cityCode)
                    startActivity(intent)
                }
            }
        }
    }

    fun readFileFromRaw(rawName: Int): String {
        return try {
            val inputReader = InputStreamReader(resources.openRawResource(rawName))
            val bufReader = BufferedReader(inputReader)
            val builder = StringBuilder()
            var line: String? = bufReader.readLine()
            while (line != null) {
                builder.append(line)
                line = bufReader.readLine()
            }
            bufReader.close()
            builder.toString()
        } catch (e: Exception) {
            e.printStackTrace()
            ""
        }
    }
}
