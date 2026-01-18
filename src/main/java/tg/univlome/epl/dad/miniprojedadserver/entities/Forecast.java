/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.miniprojedadserver.entities;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author Hordric
 */

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Forecast implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private Long id;
    private String date;
    private String dayOfWeek;
    private String description;
    private String icon;
    private Double tempDay;
    private Double tempNight;
    private Double tempMin;
    private Double tempMax;
    private Integer humidity;
    private Double windSpeed;
    private Integer pop;
    
    public Forecast() {
    }
    
    public Forecast(Long id, String date, String dayOfWeek) {
        this.id = id;
        this.date = date;
        this.dayOfWeek = dayOfWeek;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getDate() {
        return date;
    }
    
    public void setDate(String date) {
        this.date = date;
    }
    
    public String getDayOfWeek() {
        return dayOfWeek;
    }
    
    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getIcon() {
        return icon;
    }
    
    public void setIcon(String icon) {
        this.icon = icon;
    }
    
    public Double getTempDay() {
        return tempDay;
    }
    
    public void setTempDay(Double tempDay) {
        this.tempDay = tempDay;
    }
    
    public Double getTempNight() {
        return tempNight;
    }
    
    public void setTempNight(Double tempNight) {
        this.tempNight = tempNight;
    }
    
    public Double getTempMin() {
        return tempMin;
    }
    
    public void setTempMin(Double tempMin) {
        this.tempMin = tempMin;
    }
    
    public Double getTempMax() {
        return tempMax;
    }
    
    public void setTempMax(Double tempMax) {
        this.tempMax = tempMax;
    }
    
    public Integer getHumidity() {
        return humidity;
    }
    
    public void setHumidity(Integer humidity) {
        this.humidity = humidity;
    }
    
    public Double getWindSpeed() {
        return windSpeed;
    }
    
    public void setWindSpeed(Double windSpeed) {
        this.windSpeed = windSpeed;
    }
    
    public Integer getPop() {
        return pop;
    }
    
    public void setPop(Integer pop) {
        this.pop = pop;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Forecast forecast = (Forecast) o;
        return Objects.equals(id, forecast.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "Forecast{" +
                "id=" + id +
                ", date='" + date + '\'' +
                ", dayOfWeek='" + dayOfWeek + '\'' +
                ", tempDay=" + tempDay +
                ", description='" + description + '\'' +
                '}';
    }
}
