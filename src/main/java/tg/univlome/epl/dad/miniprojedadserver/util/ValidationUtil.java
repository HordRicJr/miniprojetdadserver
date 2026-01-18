/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.miniprojedadserver.util;

import tg.univlome.epl.dad.miniprojedadserver.exceptions.InvalidParameterException;

/**
 *
 * @author Hordric
 */

public class ValidationUtil {
    
    private static final String CURRENCY_PATTERN = "[A-Z]{3}";
    private static final int MIN_LATITUDE = -90;
    private static final int MAX_LATITUDE = 90;
    private static final int MIN_LONGITUDE = -180;
    private static final int MAX_LONGITUDE = 180;
    
    private ValidationUtil() {
    }
    
    public static void validateCity(String city) throws InvalidParameterException {
        if (city == null || city.trim().isEmpty()) {
            throw new InvalidParameterException("Le nom de la ville est obligatoire", "city");
        }
    }
    
    public static void validateCurrency(String currency, String paramName) throws InvalidParameterException {
        if (currency == null || currency.trim().isEmpty()) {
            throw new InvalidParameterException("La devise est obligatoire", paramName);
        }
        if (!currency.matches(CURRENCY_PATTERN)) {
            throw new InvalidParameterException("La devise doit etre au format ISO 4217 (3 lettres majuscules)", paramName);
        }
    }
    
    public static void validateLatitude(double latitude) throws InvalidParameterException {
        if (latitude < MIN_LATITUDE || latitude > MAX_LATITUDE) {
            throw new InvalidParameterException("La latitude doit etre entre -90 et 90", "latitude");
        }
    }
    
    public static void validateLongitude(double longitude) throws InvalidParameterException {
        if (longitude < MIN_LONGITUDE || longitude > MAX_LONGITUDE) {
            throw new InvalidParameterException("La longitude doit etre entre -180 et 180", "longitude");
        }
    }
    
    public static void validateForecastDays(int days) throws InvalidParameterException {
        if (days <= 0 || days > ApiConfig.MAX_FORECAST_DAYS) {
            throw new InvalidParameterException("Le nombre de jours doit etre entre 1 et " + ApiConfig.MAX_FORECAST_DAYS, "days");
        }
    }
    
    public static void validateAmount(double amount) throws InvalidParameterException {
        if (amount < 0) {
            throw new InvalidParameterException("Le montant doit etre positif ou nul", "amount");
        }
    }
}
