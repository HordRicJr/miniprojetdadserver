/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.miniprojedadserver.resources;

import tg.univlome.epl.dad.miniprojedadserver.dto.ExchangeRateDTO;
import tg.univlome.epl.dad.miniprojedadserver.entities.ExchangeRate;
import tg.univlome.epl.dad.miniprojedadserver.exceptions.ExchangeRateException;
import tg.univlome.epl.dad.miniprojedadserver.exceptions.InvalidParameterException;
import tg.univlome.epl.dad.miniprojedadserver.exceptions.ResourceNotFoundException;
import tg.univlome.epl.dad.miniprojedadserver.util.ConverterUtil;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import tg.univlome.epl.dad.miniprojedadserver.services.ExchangeRateService;

/**
 *
 * @author Hordric
 */

@Path("exchange")
public class ExchangeRateResource {
    
    @Inject
    private ExchangeRateService exchangeRateService;
    
    @GET
    @Path("rate")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getExchangeRate(@QueryParam("base") String baseCurrency, @QueryParam("target") String targetCurrency) {
        try {
            System.out.println("Requete GET /exchange/rate?base=" + baseCurrency + "&target=" + targetCurrency);
            ExchangeRate exchangeRate = exchangeRateService.getExchangeRate(baseCurrency, targetCurrency);
            ExchangeRateDTO dto = convertToExchangeRateDTO(exchangeRate);
            System.out.println("Taux de change retourne avec succes: 1 " + baseCurrency + " = " + 
                ConverterUtil.formatExchangeRate(exchangeRate.getRate()) + " " + targetCurrency);
            return Response.ok(dto).build();
        } catch (ExchangeRateException | InvalidParameterException | ResourceNotFoundException e) {
            System.out.println("Erreur lors de la recuperation du taux: " + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur: " + e.getMessage())
                    .build();
        }
    }
    
    @GET
    @Path("convert")
    @Produces(MediaType.APPLICATION_JSON)
    public Response convertCurrency(@QueryParam("amount") double amount, 
                                    @QueryParam("base") String baseCurrency, 
                                    @QueryParam("target") String targetCurrency) {
        try {
            System.out.println("Requete GET /exchange/convert?amount=" + amount + "&base=" + baseCurrency + "&target=" + targetCurrency);
            double convertedAmount = exchangeRateService.convertCurrency(amount, baseCurrency, targetCurrency);
            
            ExchangeRateDTO dto = new ExchangeRateDTO();
            dto.setBaseCurrency(baseCurrency);
            dto.setTargetCurrency(targetCurrency);
            dto.setRate(convertedAmount / amount);
            
            System.out.println("Conversion effectuee avec succes: " + 
                ConverterUtil.formatCurrency(amount, baseCurrency) + " = " + 
                ConverterUtil.formatCurrency(convertedAmount, targetCurrency));
            return Response.ok(dto).build();
        } catch (ExchangeRateException | InvalidParameterException | ResourceNotFoundException e) {
            System.out.println("Erreur lors de la conversion: " + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur: " + e.getMessage())
                    .build();
        }
    }
    
    @GET
    @Path("latest")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getLatestRates(@QueryParam("base") String baseCurrency) {
        try {
            System.out.println("Requete GET /exchange/latest?base=" + baseCurrency);
            ExchangeRate exchangeRate = exchangeRateService.getLatestRates(baseCurrency);
            ExchangeRateDTO dto = convertToExchangeRateDTO(exchangeRate);
            System.out.println("Taux recuperes avec succes");
            return Response.ok(dto).build();
        } catch (ExchangeRateException | InvalidParameterException | ResourceNotFoundException e) {
            System.out.println("Erreur lors de la recuperation des taux: " + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur: " + e.getMessage())
                    .build();
        }
    }
    
    private ExchangeRateDTO convertToExchangeRateDTO(ExchangeRate exchangeRate) {
        ExchangeRateDTO dto = new ExchangeRateDTO();
        dto.setId(exchangeRate.getId());
        dto.setBaseCurrency(exchangeRate.getBaseCurrency());
        dto.setTargetCurrency(exchangeRate.getTargetCurrency());
        dto.setRate(exchangeRate.getRate());
        dto.setDate(exchangeRate.getDate());
        dto.setTimestamp(exchangeRate.getTimestamp());
        return dto;
    }
}
