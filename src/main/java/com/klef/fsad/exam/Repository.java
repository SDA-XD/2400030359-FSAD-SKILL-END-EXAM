package com.klef.fsad.exam;

import org.springframework.data.jpa.repository.JpaRepository;

public interface Repository extends JpaRepository<Shipment, Long>
{
}