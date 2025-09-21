package com.testDocker.microservices.infouser;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class UresInfo {

    @Autowired
    private CurrencyUserRepository currencyUserRepository;

    @GetMapping(path="/getUser/{idUser}")
    public Market getUser(@PathVariable Long idUser){

        return currencyUserRepository.findByid(idUser);

    }
}
