package com.yagocloud.freteflex.domain;

import org.springframework.stereotype.Component;

@Component
public class StandartShippingCalculator implements ShippingCalculator {

    @Override
    public Double calculator(Double distance, Double weight) {
        return weight * 1 + distance * 0.5;
    }
}
