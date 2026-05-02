package com.klef.fsad.exam;

import org.springframework.stereotype.Service;

@Service
public class ShipService
{
    private final Repository repo;

    public ShipService(Repository repo)
    {
        this.repo = repo;
    }

    public Shipment addShipment(Shipment s)
    {
        return repo.save(s);
    }

    public Shipment updateShipment(Long id, Shipment s)
    {
        Shipment sh = repo.findById(id).get();

        sh.setName(s.getName());
        sh.setDate(s.getDate());
        sh.setStatus(s.getStatus());

        return repo.save(sh);
    }
}