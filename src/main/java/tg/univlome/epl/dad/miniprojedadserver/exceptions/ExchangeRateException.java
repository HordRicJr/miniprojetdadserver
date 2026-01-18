/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.miniprojedadserver.exceptions;

/**
 *
 * @author Hordric
 */

public class ExchangeRateException extends Exception {
    
    private static final long serialVersionUID = 1L;
    
    public ExchangeRateException() {
        super();
    }
    
    public ExchangeRateException(String message) {
        super(message);
    }
    
    public ExchangeRateException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public ExchangeRateException(Throwable cause) {
        super(cause);
    }
}
