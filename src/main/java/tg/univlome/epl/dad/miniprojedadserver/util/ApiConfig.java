/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.miniprojedadserver.util;

/**
 *
 * @author Hordric
 */

public class ApiConfig {
    
    public static final String OPENWEATHERMAP_BASE_URL = "https://api.openweathermap.org/data/2.5";
    public static final String OPENWEATHERMAP_API_KEY = "2c2dfab00f3e576bb74424ea653afce3";
    
    public static final String EXCHANGERATES_BASE_URL = "https://api.exchangeratesapi.io/v1";
    public static final String EXCHANGERATES_ACCESS_KEY = "7e2ec18c19e35d9ae84b1d799c53c379";
    
    public static final int DEFAULT_FORECAST_DAYS = 5;
    public static final int MAX_FORECAST_DAYS = 16;
    
    public static final String DEFAULT_UNITS = "metric";
    public static final String DEFAULT_LANG = "fr";
    
    public static final int HTTP_OK = 200;
    public static final int HTTP_BAD_REQUEST = 400;
    public static final int HTTP_NOT_FOUND = 404;
    public static final int HTTP_INTERNAL_ERROR = 500;
    
    public static final long CACHE_DURATION_MINUTES = 10;
}
