/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.miniprojedadserver.clients;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.Response;
import jakarta.json.JsonObject;
import tg.univlome.epl.dad.miniprojedadserver.entities.ExchangeRate;
import tg.univlome.epl.dad.miniprojedadserver.exceptions.ApiException;
import tg.univlome.epl.dad.miniprojedadserver.util.ApiConfig;

/**
 *
 * @author Hordric
 */

@ApplicationScoped
public class ExchangeRateApiClient {
    
    public ExchangeRate fetchExchangeRate(String baseCurrency, String targetCurrency) throws ApiException {
        try (Client client = ClientBuilder.newClient()) {
            System.out.println("Appel API ExchangeRates: " + baseCurrency + " -> " + targetCurrency);
            
            if (baseCurrency.equals("EUR")) {
                Response response = client.target(ApiConfig.EXCHANGERATES_BASE_URL)
                        .path("latest")
                        .queryParam("access_key", ApiConfig.EXCHANGERATES_ACCESS_KEY)
                        .queryParam("symbols", targetCurrency)
                        .request()
                        .get();
                
                if (response.getStatus() == 200) {
                    JsonObject jsonObject = response.readEntity(JsonObject.class);
                    ExchangeRate exchangeRate = mapJsonToExchangeRate(jsonObject, baseCurrency, targetCurrency);
                    System.out.println("Taux de change recupere avec succes");
                    return exchangeRate;
                } else {
                    System.out.println("Erreur API: " + response.getStatus());
                    throw new ApiException("Erreur lors de l'appel a l'API ExchangeRates", response.getStatus());
                }
            } else {
                Response response = client.target(ApiConfig.EXCHANGERATES_BASE_URL)
                        .path("latest")
                        .queryParam("access_key", ApiConfig.EXCHANGERATES_ACCESS_KEY)
                        .queryParam("symbols", baseCurrency + "," + targetCurrency)
                        .request()
                        .get();
                
                if (response.getStatus() == 200) {
                    JsonObject jsonObject = response.readEntity(JsonObject.class);
                    JsonObject rates = jsonObject.getJsonObject("rates");
                    
                    double baseRate = rates.getJsonNumber(baseCurrency).doubleValue();
                    double targetRate = rates.getJsonNumber(targetCurrency).doubleValue();
                    double calculatedRate = targetRate / baseRate;
                    
                    ExchangeRate exchangeRate = new ExchangeRate();
                    exchangeRate.setId(System.currentTimeMillis());
                    exchangeRate.setBaseCurrency(baseCurrency);
                    exchangeRate.setTargetCurrency(targetCurrency);
                    exchangeRate.setRate(calculatedRate);
                    exchangeRate.setDate(jsonObject.getString("date"));
                    exchangeRate.setTimestamp(jsonObject.getJsonNumber("timestamp").longValue());
                    
                    System.out.println("Taux de change calcule avec succes: 1 " + baseCurrency + " = " + calculatedRate + " " + targetCurrency);
                    return exchangeRate;
                } else {
                    System.out.println("Erreur API: " + response.getStatus());
                    throw new ApiException("Erreur lors de l'appel a l'API ExchangeRates", response.getStatus());
                }
            }
        } catch (ApiException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("Erreur lors de l'appel API taux de change: " + e.getMessage());
            throw new ApiException("Erreur lors de l'appel a l'API ExchangeRates: " + e.getMessage(), e);
        }
    }
    
    public ExchangeRate fetchLatestRates(String baseCurrency) throws ApiException {
        try (Client client = ClientBuilder.newClient()) {
            System.out.println("Appel API ExchangeRates pour tous les taux avec base: " + baseCurrency);
            
            Response response = client.target(ApiConfig.EXCHANGERATES_BASE_URL)
                    .path("latest")
                    .queryParam("access_key", ApiConfig.EXCHANGERATES_ACCESS_KEY)
                    .request()
                    .get();
            
            if (response.getStatus() == 200) {
                JsonObject jsonObject = response.readEntity(JsonObject.class);
                
                if (!baseCurrency.equals("EUR")) {
                    JsonObject rates = jsonObject.getJsonObject("rates");
                    if (!rates.containsKey(baseCurrency)) {
                        throw new ApiException("Devise " + baseCurrency + " non supportee par l'API");
                    }
                    double baseRate = rates.getJsonNumber(baseCurrency).doubleValue();
                    
                    ExchangeRate exchangeRate = new ExchangeRate();
                    exchangeRate.setId(System.currentTimeMillis());
                    exchangeRate.setBaseCurrency(baseCurrency);
                    exchangeRate.setDate(jsonObject.getString("date"));
                    exchangeRate.setTimestamp(jsonObject.getJsonNumber("timestamp").longValue());
                    exchangeRate.setRate(1.0 / baseRate);
                    
                    System.out.println("Taux calcules pour base " + baseCurrency + " (1 " + baseCurrency + " = " + (1.0/baseRate) + " EUR)");
                    return exchangeRate;
                } else {
                    ExchangeRate exchangeRate = mapJsonToLatestRates(jsonObject, baseCurrency);
                    System.out.println("Tous les taux recuperes avec succes pour EUR");
                    return exchangeRate;
                }
            } else {
                System.out.println("Erreur API: " + response.getStatus());
                throw new ApiException("Erreur lors de l'appel a l'API ExchangeRates", response.getStatus());
            }
        } catch (ApiException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("Erreur lors de l'appel API taux multiples: " + e.getMessage());
            throw new ApiException("Erreur lors de l'appel a l'API ExchangeRates: " + e.getMessage(), e);
        }
    }
    
    private ExchangeRate mapJsonToExchangeRate(JsonObject json, String baseCurrency, String targetCurrency) {
        ExchangeRate exchangeRate = new ExchangeRate();
        exchangeRate.setId(System.currentTimeMillis());
        exchangeRate.setBaseCurrency(baseCurrency);
        exchangeRate.setTargetCurrency(targetCurrency);
        exchangeRate.setDate(json.getString("date"));
        exchangeRate.setTimestamp(json.getJsonNumber("timestamp").longValue());
        
        JsonObject rates = json.getJsonObject("rates");
        Double rate = rates.getJsonNumber(targetCurrency).doubleValue();
        exchangeRate.setRate(rate);
        
        return exchangeRate;
    }
    
    private ExchangeRate mapJsonToLatestRates(JsonObject json, String baseCurrency) {
        ExchangeRate exchangeRate = new ExchangeRate();
        exchangeRate.setId(System.currentTimeMillis());
        exchangeRate.setBaseCurrency(baseCurrency);
        exchangeRate.setDate(json.getString("date"));
        exchangeRate.setTimestamp(json.getJsonNumber("timestamp").longValue());
        
        return exchangeRate;
    }
}
