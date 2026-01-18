/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.miniprojedadserver.clients;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.Response;
import jakarta.json.JsonArray;
import jakarta.json.JsonObject;
import tg.univlome.epl.dad.miniprojedadserver.entities.Weather;
import tg.univlome.epl.dad.miniprojedadserver.entities.Forecast;
import tg.univlome.epl.dad.miniprojedadserver.exceptions.ApiException;
import tg.univlome.epl.dad.miniprojedadserver.util.ApiConfig;
import tg.univlome.epl.dad.miniprojedadserver.util.DateUtil;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Hordric
 */

@ApplicationScoped
public class WeatherApiClient {
    
    public Weather fetchCurrentWeather(String city) throws ApiException {
        try (Client client = ClientBuilder.newClient()) {
            System.out.println("Appel API OpenWeatherMap pour la ville: " + city);
            
            Response response = client.target(ApiConfig.OPENWEATHERMAP_BASE_URL)
                    .path("weather")
                    .queryParam("q", city)
                    .queryParam("appid", ApiConfig.OPENWEATHERMAP_API_KEY)
                    .queryParam("units", ApiConfig.DEFAULT_UNITS)
                    .queryParam("lang", ApiConfig.DEFAULT_LANG)
                    .request()
                    .get();
            
            if (response.getStatus() == 200) {
                JsonObject jsonObject = response.readEntity(JsonObject.class);
                Weather weather = mapJsonToWeather(jsonObject);
                System.out.println("Donnees meteo recuperees avec succes");
                return weather;
            } else {
                System.out.println("Erreur API: " + response.getStatus());
                throw new ApiException("Erreur lors de l'appel a l'API OpenWeatherMap", response.getStatus());
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de l'appel API meteo: " + e.getMessage());
            throw new ApiException("Erreur lors de l'appel a l'API OpenWeatherMap", e);
        }
    }
    
    public List<Forecast> fetchForecast(String city, int days) throws ApiException {
        try (Client client = ClientBuilder.newClient()) {
            System.out.println("Appel API OpenWeatherMap pour previsions: " + city + " (" + days + " jours)");
            
            Response response = client.target(ApiConfig.OPENWEATHERMAP_BASE_URL)
                    .path("forecast")
                    .queryParam("q", city)
                    .queryParam("appid", ApiConfig.OPENWEATHERMAP_API_KEY)
                    .queryParam("units", ApiConfig.DEFAULT_UNITS)
                    .queryParam("lang", ApiConfig.DEFAULT_LANG)
                    .queryParam("cnt", days * 8)
                    .request()
                    .get();
            
            if (response.getStatus() == 200) {
                JsonObject jsonObject = response.readEntity(JsonObject.class);
                List<Forecast> forecasts = mapJsonToForecasts(jsonObject, days);
                System.out.println("Previsions recuperees avec succes: " + forecasts.size() + " jours");
                return forecasts;
            } else {
                System.out.println("Erreur API: " + response.getStatus());
                throw new ApiException("Erreur lors de l'appel a l'API OpenWeatherMap", response.getStatus());
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de l'appel API previsions: " + e.getMessage());
            throw new ApiException("Erreur lors de l'appel a l'API OpenWeatherMap", e);
        }
    }
    
    public Weather fetchWeatherByCoordinates(double latitude, double longitude) throws ApiException {
        try (Client client = ClientBuilder.newClient()) {
            System.out.println("Appel API OpenWeatherMap pour coordonnees: " + latitude + ", " + longitude);
            
            Response response = client.target(ApiConfig.OPENWEATHERMAP_BASE_URL)
                    .path("weather")
                    .queryParam("lat", latitude)
                    .queryParam("lon", longitude)
                    .queryParam("appid", ApiConfig.OPENWEATHERMAP_API_KEY)
                    .queryParam("units", ApiConfig.DEFAULT_UNITS)
                    .queryParam("lang", ApiConfig.DEFAULT_LANG)
                    .request()
                    .get();
            
            if (response.getStatus() == 200) {
                JsonObject jsonObject = response.readEntity(JsonObject.class);
                Weather weather = mapJsonToWeather(jsonObject);
                System.out.println("Donnees meteo recuperees avec succes");
                return weather;
            } else {
                System.out.println("Erreur API: " + response.getStatus());
                throw new ApiException("Erreur lors de l'appel a l'API OpenWeatherMap", response.getStatus());
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de l'appel API meteo par coordonnees: " + e.getMessage());
            throw new ApiException("Erreur lors de l'appel a l'API OpenWeatherMap", e);
        }
    }
    
    private Weather mapJsonToWeather(JsonObject json) {
        Weather weather = new Weather();
        weather.setId(json.getJsonNumber("id").longValue());
        weather.setCity(json.getString("name"));
        weather.setCountry(json.getJsonObject("sys").getString("country"));
        weather.setTimestamp(json.getJsonNumber("dt").longValue());
        
        JsonObject main = json.getJsonObject("main");
        weather.setTemperature(main.getJsonNumber("temp").doubleValue());
        weather.setFeelsLike(main.getJsonNumber("feels_like").doubleValue());
        weather.setTempMin(main.getJsonNumber("temp_min").doubleValue());
        weather.setTempMax(main.getJsonNumber("temp_max").doubleValue());
        weather.setHumidity(main.getInt("humidity"));
        weather.setPressure(main.getInt("pressure"));
        
        JsonObject wind = json.getJsonObject("wind");
        weather.setWindSpeed(wind.getJsonNumber("speed").doubleValue());
        
        JsonArray weatherArray = json.getJsonArray("weather");
        JsonObject weatherObj = weatherArray.getJsonObject(0);
        weather.setDescription(weatherObj.getString("description"));
        weather.setIcon(weatherObj.getString("icon"));
        
        return weather;
    }
    
    private List<Forecast> mapJsonToForecasts(JsonObject json, int days) {
        List<Forecast> forecasts = new ArrayList<>();
        JsonArray list = json.getJsonArray("list");
        Long forecastId = 1L;
        
        for (int i = 0; i < Math.min(days, list.size() / 8); i++) {
            JsonObject item = list.getJsonObject(i * 8);
            Forecast forecast = new Forecast();
            
            forecast.setId(forecastId++);
            forecast.setDate(item.getString("dt_txt"));
            forecast.setDayOfWeek(DateUtil.getDayOfWeek(item.getString("dt_txt")));
            
            JsonObject main = item.getJsonObject("main");
            forecast.setTempDay(main.getJsonNumber("temp").doubleValue());
            forecast.setTempMin(main.getJsonNumber("temp_min").doubleValue());
            forecast.setTempMax(main.getJsonNumber("temp_max").doubleValue());
            forecast.setHumidity(main.getInt("humidity"));
            
            JsonObject wind = item.getJsonObject("wind");
            forecast.setWindSpeed(wind.getJsonNumber("speed").doubleValue());
            
            JsonArray weatherArray = item.getJsonArray("weather");
            JsonObject weatherObj = weatherArray.getJsonObject(0);
            forecast.setDescription(weatherObj.getString("description"));
            forecast.setIcon(weatherObj.getString("icon"));
            
            if (item.containsKey("pop")) {
                forecast.setPop((int) (item.getJsonNumber("pop").doubleValue() * 100));
            } else {
                forecast.setPop(0);
            }
            
            forecasts.add(forecast);
        }
        
        return forecasts;
    }
}
