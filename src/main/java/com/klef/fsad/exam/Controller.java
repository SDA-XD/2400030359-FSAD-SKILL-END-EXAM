package com.klef.fsad.exam;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/shipment")
public class Controller
{
    private final ShipService service;

    public Controller(ShipService service)
    {
        this.service = service;
    }

    @PostMapping("/add")
    public Shipment addShipment(@RequestBody Shipment s)
    {
        return service.addShipment(s);
    }

    @PutMapping("/update/{id}")
    public Shipment updateShipment(@PathVariable Long id,
                                   @RequestBody Shipment s)
    {
        return service.updateShipment(id,s);
    }
}