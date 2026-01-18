/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.miniprojedadserver.util;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 *
 * @author Hordric
 */

public class ConverterUtil {
    
    private static final DecimalFormat TEMPERATURE_FORMAT = new DecimalFormat("#0.0", new DecimalFormatSymbols(Locale.FRENCH));
    private static final DecimalFormat RATE_FORMAT = new DecimalFormat("#0.0000", new DecimalFormatSymbols(Locale.FRENCH));
    private static final DecimalFormat CURRENCY_FORMAT = new DecimalFormat("#0.00", new DecimalFormatSymbols(Locale.FRENCH));
    
    private ConverterUtil() {
    }
    
    public static String formatTemperature(double temperature) {
        return TEMPERATURE_FORMAT.format(temperature) + " °C";
    }
    
    public static String formatExchangeRate(double rate) {
        return RATE_FORMAT.format(rate);
    }
    
    public static String formatCurrency(double amount, String currency) {
        return CURRENCY_FORMAT.format(amount) + " " + currency;
    }
    
    public static String formatHumidity(int humidity) {
        return humidity + " %";
    }
    
    public static String formatWindSpeed(double speed) {
        return TEMPERATURE_FORMAT.format(speed) + " m/s";
    }
    
    public static String formatPressure(int pressure) {
        return pressure + " hPa";
    }
    
    public static String formatPop(double pop) {
        return (int) pop + " %";
    }
}
