/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.miniprojedadserver.exceptions;

/**
 *
 * @author Hordric
 */

public class InvalidParameterException extends Exception {
    
    private static final long serialVersionUID = 1L;
    
    private String parameterName;
    
    public InvalidParameterException() {
        super();
    }
    
    public InvalidParameterException(String message) {
        super(message);
    }
    
    public InvalidParameterException(String parameterName, String message) {
        super(message);
        this.parameterName = parameterName;
    }
    
    public InvalidParameterException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public String getParameterName() {
        return parameterName;
    }
    
    public void setParameterName(String parameterName) {
        this.parameterName = parameterName;
    }
}
