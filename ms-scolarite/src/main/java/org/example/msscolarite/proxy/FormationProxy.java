package org.example.msscolarite.proxy;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.example.msscolarite.model.Formation;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-formation")
@LoadBalancerClient(name = "ms-formation")
public interface FormationProxy {

    @GetMapping("/formations/{id}")
    @CircuitBreaker(name = "fallback-formation", fallbackMethod = "fallbackFormation")
    Formation getFormation(@PathVariable("id") Long idf);

    default Formation fallbackFormation(Long idf, Throwable throwable) {
        if (idf.equals(1L))
            return new Formation("Java", 20);
        else if (idf.equals(2L))
            return new Formation("SpringBoot", 20);
        return new Formation("C++", 20);
    }
}