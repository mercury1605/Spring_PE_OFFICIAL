package org.spring_pe_official.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.spring_pe_official.entity.Customer;
import org.spring_pe_official.entity.Shipment;
import org.spring_pe_official.repository.CustomerRepo;
import org.spring_pe_official.repository.ShipmentRepo;
import org.spring_pe_official.service.ShipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class ShipmentServiceImpl implements ShipmentService {
    @Autowired
    private ShipmentRepo shipmentRepo;

    @Autowired
    private CustomerRepo customerRepo;


    @Override
    public List<Shipment> findAll() {
        return shipmentRepo.findAll();
    }

    @Override
    public void addNewShipment(Shipment shipment, String username) {
        Long customerId = shipment.getCustomer().getId();
        Customer cus = customerRepo.findById(customerId).orElse(null);

        // Thêm kiểm tra null cho customer
        if (cus == null) {
            // Hoặc ném một exception cụ thể hơn
            throw new RuntimeException("Customer not found with id: " + customerId);
        }

        shipment.setCustomer(cus);
        shipment.setCreatedBy(username);
        log.info("addNewShipment {}", shipment);

        // Bỏ try-catch, cứ để save() ném lỗi nếu có
        shipmentRepo.save(shipment);
    }

    @Override
    public boolean updateShipment(Shipment shipment) {
        log.info("updateShipment {}", shipment);
        try {
            shipmentRepo.save(shipment);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean deleteShipment(long id) {
        Shipment s = shipmentRepo.findById(id).orElse(null);
        if (s != null) {
            shipmentRepo.delete(s);
            return true;
        }
        return false;
    }

    @Override
    public Shipment findById(long id) {
        return shipmentRepo.findById(id).orElse(null);
    }
}
