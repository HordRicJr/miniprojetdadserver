/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.miniprojedadserver.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 *
 * @author Hordric
 */

public class DateUtil {
    
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy", Locale.FRENCH);
    private static final SimpleDateFormat DATETIME_FORMAT = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.FRENCH);
    private static final SimpleDateFormat API_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
    
    private DateUtil() {
    }
    
    public static String formatTimestamp(long timestamp) {
        Date date = new Date(timestamp * 1000);
        return DATETIME_FORMAT.format(date);
    }
    
    public static String formatDate(long timestamp) {
        Date date = new Date(timestamp * 1000);
        return DATE_FORMAT.format(date);
    }
    
    public static String formatApiDate(String apiDate) {
        try {
            Date date = API_DATE_FORMAT.parse(apiDate);
            return DATE_FORMAT.format(date);
        } catch (ParseException e) {
            return apiDate;
        }
    }
    
    public static String getDayOfWeek(String dateString) {
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateString);
            SimpleDateFormat dayFormat = new SimpleDateFormat("EEEE", Locale.FRENCH);
            return dayFormat.format(date);
        } catch (ParseException e) {
            return "Inconnu";
        }
    }
}
