package org.spring_pe_official.service;

import org.spring_pe_official.entity.Shipment;

import java.util.List;

public interface ShipmentService {

    List<Shipment> findAll();

    void addNewShipment(Shipment shipment, String username);

    boolean updateShipment(Shipment shipment);

    boolean deleteShipment(long id);

    Shipment findById(long id);


}
