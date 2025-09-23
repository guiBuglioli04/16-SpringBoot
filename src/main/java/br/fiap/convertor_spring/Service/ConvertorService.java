package br.fiap.convertor_spring.Service;

import org.springframework.stereotype.Service;

@Service
public class ConvertorService {
    public double converterParaFahrenheit(double celcius){
        double fahrenheit = (celcius * 9) / 5 + 32;
        return fahrenheit;
    }
}
