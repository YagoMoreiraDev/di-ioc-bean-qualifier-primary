package com.yagocloud.freteflex.domain;

public interface ShippingCalculator {
    Double calculator(Double distance, Double weight);
}
