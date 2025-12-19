package com.example.xmm11;

public class City {
    private String name;
    private String weatherType;
    private int currentTemp;
    private int feelsLike;
    private int morningTemp;
    private int dayTemp;
    private int eveningTemp;
    private int weatherIcon;

    public City(String name, String weatherType, int currentTemp,
                int feelsLike, int morningTemp, int dayTemp,
                int eveningTemp, int weatherIcon) {
        this.name = name;
        this.weatherType = weatherType;
        this.currentTemp = currentTemp;
        this.feelsLike = feelsLike;
        this.morningTemp = morningTemp;
        this.dayTemp = dayTemp;
        this.eveningTemp = eveningTemp;
        this.weatherIcon = weatherIcon;
    }

    public String getName() { return name; }
    public String getWeatherType() { return weatherType; }
    public int getCurrentTemp() { return currentTemp; }
    public int getFeelsLike() { return feelsLike; }
    public int getMorningTemp() { return morningTemp; }
    public int getDayTemp() { return dayTemp; }
    public int getEveningTemp() { return eveningTemp; }
    public int getWeatherIcon() { return weatherIcon; }
}
