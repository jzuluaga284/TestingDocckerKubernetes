package com.testDocker.microservices.consultinfouser;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;

@RestController
public class UserController {
    @Autowired
    private MarketProxy marketProxy;
    @GetMapping("/get-market/{idUser}")
    public Market  getMarket(@PathVariable Long idUser){

        HashMap<String,Long> uriVariables = new HashMap<>();
        uriVariables.put("idUser",idUser);

        ResponseEntity<Market> responseEntity = new RestTemplate().getForEntity("http://localhost:8000/getUser/{idUser}",Market.class, uriVariables);
        Market market = responseEntity.getBody();


        return new Market(market.getId(), market.getName(),market.getBirthDate());
    }

    @GetMapping("/get-market-feign/{idUser}")
    public Market  getMarketFeign(@PathVariable Long idUser){

        HashMap<String,Long> uriVariables = new HashMap<>();
        uriVariables.put("idUser",idUser);

        Market market = marketProxy.retriveMarket(idUser);

        return new Market(market.getId(), market.getName(),market.getBirthDate());
    }

}
