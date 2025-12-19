package com.example.xmm11;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ChooseActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_choose);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // Получаем список городов
        List<City> cities = CitiesData.getCities();

        setupCityClickListeners(cities);
    }

    private void setupCityClickListeners(List<City> cities) {
        LinearLayout city1 = findViewById(R.id.layout_borisoglebsk);
        city1.setOnClickListener(v -> openWeatherActivity(cities.get(5)));

        LinearLayout city2 = findViewById(R.id.layout_moscow);
        city2.setOnClickListener(v -> openWeatherActivity(cities.get(0)));

        LinearLayout city3 = findViewById(R.id.layout_voronezh);
        city3.setOnClickListener(v -> openWeatherActivity(cities.get(4)));

        LinearLayout city4 = findViewById(R.id.layout_saratov);
        city4.setOnClickListener(v -> openWeatherActivity(cities.get(1)));

        LinearLayout city5 = findViewById(R.id.layout_volgograd);
        city5.setOnClickListener(v -> openWeatherActivity(cities.get(3)));

        LinearLayout city6 = findViewById(R.id.layout_tambov);
        city6.setOnClickListener(v -> openWeatherActivity(cities.get(2)));
    }

    private void openWeatherActivity(City city) {
        Intent intent = new Intent(this, WeatherActivity.class);

        intent.putExtra("city_name", city.getName());
        intent.putExtra("weather_type", city.getWeatherType());
        intent.putExtra("current_temp", city.getCurrentTemp());
        intent.putExtra("feels_like", city.getFeelsLike());
        intent.putExtra("morning_temp", city.getMorningTemp());
        intent.putExtra("day_temp", city.getDayTemp());
        intent.putExtra("evening_temp", city.getEveningTemp());
        intent.putExtra("weather_icon", city.getWeatherIcon());

        startActivity(intent);
    }

}