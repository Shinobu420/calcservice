package de.hsrm.mi.devops.calcservice.clients;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;

public interface AddClient {
    @GetExchange("/add")
    int add(@RequestParam("x") int x, @RequestParam("y") int y);
}