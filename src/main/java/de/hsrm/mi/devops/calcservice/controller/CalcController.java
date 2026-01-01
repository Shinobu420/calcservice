package de.hsrm.mi.devops.calcservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import de.hsrm.mi.devops.calcservice.services.CalcService;
import io.micrometer.core.annotation.Timed;

@RestController
@Timed("CalcController")
public class CalcController {

    private final CalcService calcService;

    public CalcController(CalcService calcService) {
        this.calcService = calcService;
    }

    @GetMapping("/listsum")
    public String listSum(@RequestParam("list") String list) {
        return calcService.romanListSum(list);
    }
}