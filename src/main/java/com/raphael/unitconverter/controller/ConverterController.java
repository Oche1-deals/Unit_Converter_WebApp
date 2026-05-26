package com.raphael.unitconverter.controller;

import com.raphael.unitconverter.service.ConversionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ConverterController {
    private final ConversionService conversionService;

    public ConverterController(ConversionService conversionService) {
        this.conversionService = conversionService;
    }

    @GetMapping("/")
    public String homePage(){
        return "index";
    }

    @GetMapping("/length")
    public String lengthPage(){
        return "length";
    }

    @GetMapping("/weight")
    public String weightPage() {
        return "weight";
    }
    @GetMapping("/temperature")
    public String temperaturePage() {
        return "temperature";
    }

    @PostMapping("/length")
    public String convertLength(
            @RequestParam double value,
            @RequestParam String fromUnit,
            @RequestParam String toUnit,
            Model model
    ){
        double result = conversionService.convertLength(
                value,
                fromUnit,
                toUnit
        );
        result = Math.round(result * 10000.0) / 10000.0;

        model.addAttribute("result", result);
        model.addAttribute("value", value);
        model.addAttribute("fromUnit", fromUnit);
        model.addAttribute("toUnit", toUnit);

        return "length";
    }
    @PostMapping("/weight")
    public String convertWeight(
            @RequestParam double value,
            @RequestParam String fromUnit,
            @RequestParam String toUnit,
            Model model
    ) {

        double result = conversionService.convertWeight(
                value,
                fromUnit,
                toUnit
        );

        result = Math.round(result * 10000.0) / 10000.0;

        model.addAttribute("result", result);
        model.addAttribute("value", value);
        model.addAttribute("fromUnit", fromUnit);
        model.addAttribute("toUnit", toUnit);

        return "weight";
    }
    @PostMapping("/temperature")
    public String convertTemperature(
            @RequestParam double value,
            @RequestParam String fromUnit,
            @RequestParam String toUnit,
            Model model
    ) {

        double result = conversionService.convertTemperature(value, fromUnit, toUnit);

        result = Math.round(result * 10000.0) / 10000.0;

        model.addAttribute("result", result);
        model.addAttribute("value", value);
        model.addAttribute("fromUnit", fromUnit);
        model.addAttribute("toUnit", toUnit);

        return "temperature";
    }
}
