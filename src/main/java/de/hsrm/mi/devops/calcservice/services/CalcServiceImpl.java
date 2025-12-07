package de.hsrm.mi.devops.calcservice.services;

import de.hsrm.mi.devops.calcservice.clients.AddClient;
import de.hsrm.mi.devops.calcservice.clients.ConversionClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class CalcServiceImpl implements CalcService {

    private final AddClient addClient;
    private final ConversionClient conversionClient;

    @Value("${troedelfaktor:0}")
    private int troedelfaktor;

    public CalcServiceImpl(AddClient addClient, ConversionClient conversionClient) {
        this.addClient = addClient;
        this.conversionClient = conversionClient;
    }

    @Override
    public String romanListSum(String roemnums) {
        if (roemnums == null || roemnums.trim().isEmpty()) {
            return "";
        }

        try {
            // Split by whitespace
            String[] romans = roemnums.trim().split("\\s+");
            int currentSum = 0;

            for (String roman : romans) {
                // 1. Convert to decimal using ConversionService
                int val = conversionClient.fromRoman(roman);

                // 2. Add using AddService (Do not add locally with +)
                currentSum = addClient.add(currentSum, val);
            }

            // 3. Convert result back using ConversionService
            String result = conversionClient.toRoman(currentSum);

            // 4. Delay logic: count of numbers * troedelfaktor
            if (troedelfaktor > 0) {
                long delay = (long) romans.length * troedelfaktor;
                try {
                    Thread.sleep(delay);
                } catch (InterruptedException ignored) {
                }
            }

            return result;

        } catch (Exception e) {
            // Requirement: Map external errors to CalcException
            throw new CalcException("Calculation failed: " + e.getMessage());
        }
    }
}