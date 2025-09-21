package com.testDocker.microservices.consultinfouser;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "info-user", url="localhost:8000")
public interface MarketProxy {

    @GetMapping("/getUser/{idUser}")
    public Market retriveMarket(@PathVariable Long idUser);


}
