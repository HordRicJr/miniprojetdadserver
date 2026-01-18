/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.miniprojedadserver.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import tg.univlome.epl.dad.miniprojedadserver.clients.WeatherApiClient;
import tg.univlome.epl.dad.miniprojedadserver.entities.Weather;
import tg.univlome.epl.dad.miniprojedadserver.entities.Forecast;
import tg.univlome.epl.dad.miniprojedadserver.exceptions.WeatherException;
import tg.univlome.epl.dad.miniprojedadserver.exceptions.InvalidParameterException;
import tg.univlome.epl.dad.miniprojedadserver.exceptions.ResourceNotFoundException;
import tg.univlome.epl.dad.miniprojedadserver.util.ValidationUtil;
import java.util.List;

/**
 *
 * @author Hordric
 */

@ApplicationScoped
public class WeatherService {
    
    @Inject
    private WeatherApiClient weatherApiClient;
    
    public Weather getCurrentWeather(String city) throws InvalidParameterException, ResourceNotFoundException, WeatherException {
        ValidationUtil.validateCity(city);
        
        try {
            System.out.println("Recuperation meteo actuelle pour la ville: " + city);
            Weather weather = weatherApiClient.fetchCurrentWeather(city);
            
            if (weather == null) {
                System.out.println("Aucune donnee meteo trouvee pour: " + city);
                throw new ResourceNotFoundException("Meteo", city);
            }
            
            System.out.println("Meteo recuperee avec succes pour: " + city);
            return weather;
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("Erreur lors de la recuperation de la meteo: " + e.getMessage());
            throw new WeatherException("Erreur lors de la recuperation de la meteo pour " + city, e);
        }
    }
    
    public List<Forecast> getForecast(String city, int days) throws InvalidParameterException, ResourceNotFoundException, WeatherException {
        ValidationUtil.validateCity(city);
        ValidationUtil.validateForecastDays(days);
        
        try {
            System.out.println("Recuperation previsions pour " + days + " jours - ville: " + city);
            List<Forecast> forecasts = weatherApiClient.fetchForecast(city, days);
            
            if (forecasts == null || forecasts.isEmpty()) {
                System.out.println("Aucune prevision trouvee pour: " + city);
                throw new ResourceNotFoundException("Previsions", city);
            }
            
            System.out.println("Previsions recuperees avec succes: " + forecasts.size() + " jours");
            return forecasts;
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("Erreur lors de la recuperation des previsions: " + e.getMessage());
            throw new WeatherException("Erreur lors de la recuperation des previsions pour " + city, e);
        }
    }
    
    public Weather getWeatherByCoordinates(double latitude, double longitude) throws InvalidParameterException, ResourceNotFoundException, WeatherException {
        ValidationUtil.validateLatitude(latitude);
        ValidationUtil.validateLongitude(longitude);
        
        try {
            System.out.println("Recuperation meteo pour coordonnees: " + latitude + ", " + longitude);
            Weather weather = weatherApiClient.fetchWeatherByCoordinates(latitude, longitude);
            
            if (weather == null) {
                System.out.println("Aucune donnee meteo trouvee pour les coordonnees");
                throw new ResourceNotFoundException("Meteo", "lat=" + latitude + ", lon=" + longitude);
            }
            
            System.out.println("Meteo recuperee avec succes pour les coordonnees");
            return weather;
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("Erreur lors de la recuperation de la meteo par coordonnees: " + e.getMessage());
            throw new WeatherException("Erreur lors de la recuperation de la meteo", e);
        }
    }
}
