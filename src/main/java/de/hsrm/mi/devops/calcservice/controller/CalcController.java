package de.hsrm.mi.devops.calcservice.controller;

import de.hsrm.mi.devops.calcservice.services.CalcService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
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