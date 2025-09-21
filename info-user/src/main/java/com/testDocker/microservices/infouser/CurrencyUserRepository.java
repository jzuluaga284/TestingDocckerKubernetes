package com.testDocker.microservices.infouser;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CurrencyUserRepository extends JpaRepository<Market,Long> {

    public Market findByid(Long id);

}
