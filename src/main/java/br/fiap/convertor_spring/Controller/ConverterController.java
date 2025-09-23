package br.fiap.convertor_spring.Controller;

import br.fiap.convertor_spring.Service.ConvertorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ConverterController {

    private ConvertorService service;
    public ConverterController(ConvertorService service){
        this.service = service;
    }

    @PostMapping("/converter")
    public String converter (@RequestParam double celcius, Model model) {
        model.addAttribute("fahrenheit", service.converterParaFahrenheit(celcius));
        return "index";
    }
}
