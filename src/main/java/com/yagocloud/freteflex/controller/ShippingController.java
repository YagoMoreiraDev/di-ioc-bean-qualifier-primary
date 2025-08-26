package com.yagocloud.freteflex.controller;

import com.yagocloud.freteflex.dto.ShippingResponseDTO;
import com.yagocloud.freteflex.service.ShippingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/freteflex")
public class ShippingController {

    private final ShippingService shippingService;

    public ShippingController(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    @GetMapping("/calculate")
    public ResponseEntity<ShippingResponseDTO> calcular(@RequestParam("type") String shippingType,
                                                        @RequestParam("distance") Double distance,
                                                        @RequestParam("weight") Double weight) {
        var cost = shippingService.calculate(shippingType, distance, weight);

        return ResponseEntity.ok(new ShippingResponseDTO(cost));
    }

}
