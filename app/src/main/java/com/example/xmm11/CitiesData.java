package com.example.xmm11;

import java.util.ArrayList;
import java.util.List;
public class CitiesData {
    public static List<City> getCities() {
        List<City> cities = new ArrayList<>();

        cities.add(new City("Москва", "Ливень", 15, 12, 7, 15, 8, R.drawable.rainy));
        cities.add(new City("Саратов", "Солнечно", 25, 22, 17, 27, 18, R.drawable.sunny));
        cities.add(new City("Тамбов", "Облачно", 16, 22, 9, 16, 10, R.drawable.oobl));
        cities.add(new City("Волгоград", "Ливни с грозами", 17, 22, 10, 17, 11, R.drawable.rwg));
        cities.add(new City("Воронеж", "Переменная облачность", 31, 28, 18, 31, 15, R.drawable.obl));
        cities.add(new City("Борисоглебск", "Переменная облачность", 20, 22, 12, 21, 11, R.drawable.obl));

        return cities;
    }
}
