/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.miniprojedadserver.exceptions;

/**
 *
 * @author Hordric
 */

public class WeatherException extends Exception {
    
    private static final long serialVersionUID = 1L;
    
    public WeatherException() {
        super();
    }
    
    public WeatherException(String message) {
        super(message);
    }
    
    public WeatherException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public WeatherException(Throwable cause) {
        super(cause);
    }
}
