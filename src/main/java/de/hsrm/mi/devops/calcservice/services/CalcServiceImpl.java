package de.hsrm.mi.devops.calcservice.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import de.hsrm.mi.devops.calcservice.clients.AddClient;
import de.hsrm.mi.devops.calcservice.clients.ConversionClient;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;

@Service
public class CalcServiceImpl implements CalcService {

    private final AddClient addClient;
    private final ConversionClient conversionClient;
    private final Counter laengenZaehler;

    @Value("${troedelfaktor:0}")
    private int troedelfaktor;

    public CalcServiceImpl(AddClient addClient, ConversionClient conversionClient, MeterRegistry registry) {
        this.addClient = addClient;
        this.conversionClient = conversionClient;
        this.laengenZaehler = Counter.builder("listsumparamlaenge").register(registry);
    }

    @Override
    public String romanListSum(String roemnums) {
        if (roemnums == null || roemnums.trim().isEmpty()) {
            return "";
        }

        try {
            // Split by whitespace
            String[] romans = roemnums.trim().split("\\s+");
            laengenZaehler.increment(romans.length);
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