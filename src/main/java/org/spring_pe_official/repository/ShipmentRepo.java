package org.spring_pe_official.repository;

import org.spring_pe_official.entity.Shipment;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ShipmentRepo  extends JpaRepository<Shipment, Long> {
}
