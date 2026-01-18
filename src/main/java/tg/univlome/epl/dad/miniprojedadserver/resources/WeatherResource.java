/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.miniprojedadserver.resources;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import tg.univlome.epl.dad.miniprojedadserver.services.WeatherService;
import tg.univlome.epl.dad.miniprojedadserver.entities.Weather;
import tg.univlome.epl.dad.miniprojedadserver.entities.Forecast;
import tg.univlome.epl.dad.miniprojedadserver.dto.WeatherDTO;
import tg.univlome.epl.dad.miniprojedadserver.dto.ForecastDTO;
import tg.univlome.epl.dad.miniprojedadserver.exceptions.InvalidParameterException;
import tg.univlome.epl.dad.miniprojedadserver.exceptions.ResourceNotFoundException;
import tg.univlome.epl.dad.miniprojedadserver.exceptions.WeatherException;
import tg.univlome.epl.dad.miniprojedadserver.util.ConverterUtil;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Hordric
 */

@Path("weather")
public class WeatherResource {
    
    @Inject
    private WeatherService weatherService;
    
    @GET
    @Path("current")
    public Response getCurrentWeather(@QueryParam("city") String city) {
        try {
            System.out.println("Requete GET /weather/current?city=" + city);
            Weather weather = weatherService.getCurrentWeather(city);
            WeatherDTO weatherDTO = convertToWeatherDTO(weather);
            System.out.println("Meteo retournee avec succes - Temperature: " + 
                ConverterUtil.formatTemperature(weather.getTemperature()) + 
                ", Humidite: " + ConverterUtil.formatHumidity(weather.getHumidity()));
            return Response.ok(weatherDTO).build();
        } catch (InvalidParameterException | ResourceNotFoundException | WeatherException e) {
            System.out.println("Erreur lors de la recuperation de la meteo: " + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur: " + e.getMessage())
                    .build();
        }
    }
    
    @GET
    @Path("forecast")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getForecast(@QueryParam("city") String city, @QueryParam("days") int days) {
        try {
            System.out.println("Requete GET /weather/forecast?city=" + city + "&days=" + days);
            
            if (days <= 0) {
                days = 5;
            }
            
            List<Forecast> forecasts = weatherService.getForecast(city, days);
            List<ForecastDTO> forecastDTOs = convertToForecastDTOs(forecasts);
            System.out.println("Previsions retournees avec succes: " + forecastDTOs.size() + " jours");
            return Response.ok(forecastDTOs).build();
        } catch (InvalidParameterException | ResourceNotFoundException | WeatherException e) {
            System.out.println("Erreur lors de la recuperation des previsions: " + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur: " + e.getMessage())
                    .build();
        }
    }
    
    @GET
    @Path("coordinates")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getWeatherByCoordinates(@QueryParam("lat") double latitude, @QueryParam("lon") double longitude) {
        try {
            System.out.println("Requete GET /weather/coordinates?lat=" + latitude + "&lon=" + longitude);
            Weather weather = weatherService.getWeatherByCoordinates(latitude, longitude);
            WeatherDTO weatherDTO = convertToWeatherDTO(weather);
            System.out.println("Meteo retournee avec succes - " + weather.getCity() + 
                ": " + ConverterUtil.formatTemperature(weather.getTemperature()));
            return Response.ok(weatherDTO).build();
        } catch (InvalidParameterException | ResourceNotFoundException | WeatherException e) {
            System.out.println("Erreur lors de la recuperation de la meteo par coordonnees: " + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur: " + e.getMessage())
                    .build();
        }
    }
    
    private WeatherDTO convertToWeatherDTO(Weather weather) {
        WeatherDTO dto = new WeatherDTO();
        dto.setId(weather.getId());
        dto.setCity(weather.getCity());
        dto.setCountry(weather.getCountry());
        dto.setDescription(weather.getDescription());
        dto.setIcon(weather.getIcon());
        dto.setTemperature(weather.getTemperature());
        dto.setFeelsLike(weather.getFeelsLike());
        dto.setTempMin(weather.getTempMin());
        dto.setTempMax(weather.getTempMax());
        dto.setHumidity(weather.getHumidity());
        dto.setPressure(weather.getPressure());
        dto.setWindSpeed(weather.getWindSpeed());
        dto.setTimestamp(weather.getTimestamp());
        return dto;
    }
    
    private List<ForecastDTO> convertToForecastDTOs(List<Forecast> forecasts) {
        List<ForecastDTO> dtos = new ArrayList<>();
        for (Forecast forecast : forecasts) {
            ForecastDTO dto = new ForecastDTO();
            dto.setId(forecast.getId());
            dto.setDate(forecast.getDate());
            dto.setDayOfWeek(forecast.getDayOfWeek());
            dto.setDescription(forecast.getDescription());
            dto.setIcon(forecast.getIcon());
            dto.setTempDay(forecast.getTempDay());
            dto.setTempNight(forecast.getTempNight());
            dto.setTempMin(forecast.getTempMin());
            dto.setTempMax(forecast.getTempMax());
            dto.setHumidity(forecast.getHumidity());
            dto.setWindSpeed(forecast.getWindSpeed());
            dto.setPop(forecast.getPop());
            dtos.add(dto);
        }
        return dtos;
    }
}
