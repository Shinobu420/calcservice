package de.hsrm.mi.devops.calcservice.clients;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;

public interface ConversionClient {
    // Defines GET /fromRoman?x=...
    @GetExchange("/fromRoman")
    int fromRoman(@RequestParam("x") String x);

    // Defines GET /toRoman?x=...
    @GetExchange("/toRoman")
    String toRoman(@RequestParam("x") int x);
}