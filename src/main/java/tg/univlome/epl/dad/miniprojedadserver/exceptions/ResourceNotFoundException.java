/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.miniprojedadserver.exceptions;

/**
 *
 * @author Hordric
 */

public class ResourceNotFoundException extends Exception {
    
    private static final long serialVersionUID = 1L;
    
    private String resourceType;
    private String resourceIdentifier;
    
    public ResourceNotFoundException() {
        super();
    }
    
    public ResourceNotFoundException(String message) {
        super(message);
    }
    
    public ResourceNotFoundException(String resourceType, String resourceIdentifier) {
        super(resourceType + " non trouve: " + resourceIdentifier);
        this.resourceType = resourceType;
        this.resourceIdentifier = resourceIdentifier;
    }
    
    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public String getResourceType() {
        return resourceType;
    }
    
    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }
    
    public String getResourceIdentifier() {
        return resourceIdentifier;
    }
    
    public void setResourceIdentifier(String resourceIdentifier) {
        this.resourceIdentifier = resourceIdentifier;
    }
}
