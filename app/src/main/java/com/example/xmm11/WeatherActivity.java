package com.example.xmm11;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class WeatherActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_weather);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        AppCompatButton btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> finish());

        String cityName = getIntent().getStringExtra("city_name");
        String weatherType = getIntent().getStringExtra("weather_type");
        int currentTemp = getIntent().getIntExtra("current_temp", 0);
        int feelsLike = getIntent().getIntExtra("feels_like", 0);
        int morningTemp = getIntent().getIntExtra("morning_temp", 0);
        int dayTemp = getIntent().getIntExtra("day_temp", 0);
        int eveningTemp = getIntent().getIntExtra("evening_temp", 0);
        int weatherIcon = getIntent().getIntExtra("weather_icon", 0);

        TextView tvCityName = findViewById(R.id.tv_city_name);
        ImageView ivWeatherIcon = findViewById(R.id.iv_weather_icon);
        TextView tvWeatherType = findViewById(R.id.tv_weather_type);
        TextView tvCurrentTemp = findViewById(R.id.tv_current_temp);
        TextView tvFeelsLike = findViewById(R.id.tv_feels_like);
        TextView tvMorningTemp = findViewById(R.id.tv_morning_temp);
        TextView tvDayTemp = findViewById(R.id.tv_day_temp);
        TextView tvEveningTemp = findViewById(R.id.tv_evening_temp);

        tvCityName.setText(cityName);
        ivWeatherIcon.setImageResource(weatherIcon);
        tvWeatherType.setText(weatherType);
        tvCurrentTemp.setText(currentTemp + "°");
        tvFeelsLike.setText("ощущается как " + feelsLike + "°");
        tvMorningTemp.setText(morningTemp + "°");
        tvDayTemp.setText(dayTemp + "°");
        tvEveningTemp.setText(eveningTemp + "°");

    }
}