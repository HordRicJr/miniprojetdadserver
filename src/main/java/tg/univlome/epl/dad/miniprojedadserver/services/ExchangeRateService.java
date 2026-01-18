/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.miniprojedadserver.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import tg.univlome.epl.dad.miniprojedadserver.clients.ExchangeRateApiClient;
import tg.univlome.epl.dad.miniprojedadserver.entities.ExchangeRate;
import tg.univlome.epl.dad.miniprojedadserver.exceptions.ExchangeRateException;
import tg.univlome.epl.dad.miniprojedadserver.exceptions.InvalidParameterException;
import tg.univlome.epl.dad.miniprojedadserver.exceptions.ResourceNotFoundException;
import tg.univlome.epl.dad.miniprojedadserver.util.ValidationUtil;

/**
 *
 * @author Hordric
 */

@ApplicationScoped
public class ExchangeRateService {
    
    @Inject
    private ExchangeRateApiClient exchangeRateApiClient;
    
    public ExchangeRate getExchangeRate(String baseCurrency, String targetCurrency) throws InvalidParameterException, ResourceNotFoundException, ExchangeRateException {
        ValidationUtil.validateCurrency(baseCurrency, "baseCurrency");
        ValidationUtil.validateCurrency(targetCurrency, "targetCurrency");
        
        try {
            System.out.println("Recuperation taux de change: " + baseCurrency + " -> " + targetCurrency);
            ExchangeRate exchangeRate = exchangeRateApiClient.fetchExchangeRate(baseCurrency, targetCurrency);
            
            if (exchangeRate == null || exchangeRate.getRate() == null) {
                System.out.println("Taux de change non trouve: " + baseCurrency + "/" + targetCurrency);
                throw new ResourceNotFoundException("Taux de change", baseCurrency + "/" + targetCurrency);
            }
            
            System.out.println("Taux recupere: 1 " + baseCurrency + " = " + exchangeRate.getRate() + " " + targetCurrency);
            return exchangeRate;
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("Erreur lors de la recuperation du taux: " + e.getMessage());
            throw new ExchangeRateException("Erreur lors de la recuperation du taux de change", e);
        }
    }
    
    public double convertCurrency(double amount, String baseCurrency, String targetCurrency) throws InvalidParameterException, ResourceNotFoundException, ExchangeRateException {
        ValidationUtil.validateAmount(amount);
        
        try {
            System.out.println("Conversion: " + amount + " " + baseCurrency + " -> " + targetCurrency);
            ExchangeRate exchangeRate = getExchangeRate(baseCurrency, targetCurrency);
            double convertedAmount = amount * exchangeRate.getRate();
            System.out.println("Resultat conversion: " + convertedAmount + " " + targetCurrency);
            return convertedAmount;
        } catch (InvalidParameterException | ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("Erreur lors de la conversion: " + e.getMessage());
            throw new ExchangeRateException("Erreur lors de la conversion de devise", e);
        }
    }
    
    public ExchangeRate getLatestRates(String baseCurrency) throws InvalidParameterException, ResourceNotFoundException, ExchangeRateException {
        ValidationUtil.validateCurrency(baseCurrency, "baseCurrency");
        
        try {
            System.out.println("Recuperation de tous les taux pour: " + baseCurrency);
            ExchangeRate rates = exchangeRateApiClient.fetchLatestRates(baseCurrency);
            
            if (rates == null) {
                System.out.println("Aucun taux trouve pour: " + baseCurrency);
                throw new ResourceNotFoundException("Taux de change", baseCurrency);
            }
            
            System.out.println("Taux recuperes avec succes pour: " + baseCurrency);
            return rates;
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("Erreur lors de la recuperation des taux: " + e.getMessage());
            throw new ExchangeRateException("Erreur lors de la recuperation des taux", e);
        }
    }
}
