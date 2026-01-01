package de.hsrm.mi.devops.calcservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import de.hsrm.mi.devops.calcservice.services.CalcService;
import io.micrometer.core.annotation.Timed;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;

@RestController
@Timed("calc.controller")
public class CalcController {

    private final CalcService calcService;
    private final Counter laengenZaehler;

    public CalcController(CalcService calcService, MeterRegistry registry) {
        this.calcService = calcService;
        this.laengenZaehler = Counter.builder("listsumparamlaenge").register(registry);
    }

    @GetMapping("/listsum")
    public String listSum(@RequestParam("list") String list) {
        laengenZaehler.increment(list.length());
        return calcService.romanListSum(list);
    }
}