package com.example.android8

import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.TextView
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.RequestQueue
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.example.android8.model.Forecast
import com.example.android8.model.Weather
import com.google.gson.Gson
import kotlin.math.roundToInt

class Main2Activity : AppCompatActivity() {

    val baseURL = "http://t.weather.sojson.com/api/weather/city/"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        setContentView(R.layout.activity_main2)

        val header = findViewById<View>(R.id.ll_header)
        ViewCompat.setOnApplyWindowInsetsListener(header) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(v.paddingLeft, bars.top + v.paddingTop, v.paddingRight, v.paddingBottom)
            insets
        }
        val listView = findViewById<ListView>(R.id.listView)
        ViewCompat.setOnApplyWindowInsetsListener(listView) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(v.paddingLeft, v.paddingTop, v.paddingRight, bars.bottom)
            insets
        }

        val textViewCity = findViewById<TextView>(R.id.textView_city)
        val textViewProvince = findViewById<TextView>(R.id.textView_province)
        val textViewWendu = findViewById<TextView>(R.id.textView_wendu)
        val textViewShidu = findViewById<TextView>(R.id.textView_shidu)
        val textViewUpdate = findViewById<TextView>(R.id.textView_update)
        val imageView = findViewById<ImageView>(R.id.imageView)
        val llStatus = findViewById<LinearLayout>(R.id.ll_status)
        val textViewStatus = findViewById<TextView>(R.id.textView_status)

        val cityCode: String? = intent.getStringExtra("city_code")
        findViewById<View>(R.id.textView_back).setOnClickListener { finish() }
        val queue: RequestQueue = Volley.newRequestQueue(this)
        val stringRequest = StringRequest(baseURL + cityCode, { response: String ->
            val gson = Gson()
            val weather: Weather = gson.fromJson(response, Weather::class.java)
            val data = weather.data
            val firstDay: Forecast? = data?.forecast?.firstOrNull()

            textViewCity.text = weather.cityInfo?.city
            textViewProvince.text = weather.cityInfo?.parent
            textViewShidu.text = "湿度 ${data?.shidu}"
            textViewUpdate.text = "更新 ${weather.cityInfo?.updateTime}"
            textViewWendu.text = "${data?.wendu?.toDoubleOrNull()?.roundToInt() ?: data?.wendu}°"

            when (firstDay?.type) {
                "晴" -> imageView.setImageResource(R.drawable.sun)
                "多云" -> imageView.setImageResource(R.drawable.cloud)
                "阴" -> imageView.setImageResource(R.drawable.mcloud)
                "小雨", "中雨", "大雨", "暴雨", "阵雨", "雷阵雨" -> imageView.setImageResource(R.drawable.rain)
                "小雪", "中雪", "大雪", "雨夹雪" -> imageView.setImageResource(R.drawable.snow)
                else -> imageView.setImageResource(R.drawable.cloud)
            }

            val adapter = ArrayAdapter<Forecast>(
                this,
                android.R.layout.simple_list_item_1,
                data?.forecast ?: emptyList()
            )
            listView.adapter = adapter
            llStatus.visibility = View.GONE

            Log.d("Main2Activity", "${weather.cityInfo?.city} ${weather.cityInfo?.parent}")
        }, { error ->
            textViewStatus.text = "天气数据获取失败\n${error.message ?: "请检查网络"}\n点击屏幕重试"
            llStatus.setOnClickListener { recreate() }
            Log.d("Main2Activity", "$error")
        })
        queue.add(stringRequest)
    }
}
