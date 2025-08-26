package com.yagocloud.freteflex.service;

import com.yagocloud.freteflex.domain.ExpressShippingCalculator;
import com.yagocloud.freteflex.domain.StandartShippingCalculator;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    private final StandartShippingCalculator standartShippingCalculator;
    private final ExpressShippingCalculator expressShippingCalculator;

    public ShippingService(StandartShippingCalculator standartShippingCalculator, ExpressShippingCalculator expressShippingCalculator) {
        this.standartShippingCalculator = standartShippingCalculator;
        this.expressShippingCalculator = expressShippingCalculator;
    }

    public Double calculate(String shippingType,
                            Double distance,
                            Double weight) {
        if(shippingType.equalsIgnoreCase("standard")) {
            return standartShippingCalculator.calculator(distance, weight);
        } else {
            return expressShippingCalculator.calculator(distance, weight);
        }
    }
}
