package org.spring_pe_official.controller;


import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.spring_pe_official.entity.Shipment;
import org.spring_pe_official.entity.UserAccount;
import org.spring_pe_official.service.CustomerService;
import org.spring_pe_official.service.ShipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Slf4j
@Controller
@RequestMapping("/shipments")
public class ShipmentController {


    @Autowired
    private ShipmentService shipmentService;

    @Autowired
    private CustomerService customerService;


    @GetMapping("")
    public String show(Model model) {
        loadData(model, false);
        return "shipments";
    }


    @PostMapping("/action")
    public String handleAction(Model model,
                               @Valid @ModelAttribute("shipmentForm") Shipment shipment,
                               BindingResult bindingResult,
                               HttpSession session) {

        log.info("shipment action: {}", shipment);

        UserAccount acc = (UserAccount) session.getAttribute("loggedInUser");
        boolean hasErrors = false;
        boolean editMode = shipment.getId() != null;
        //start validation
        if (acc.getRole() == 1) {
            model.addAttribute("errMsg", "You can't do this function");
            hasErrors = true;
        }

        if (bindingResult.hasErrors()) {
            hasErrors = true;
        }

        if (editMode) {
            if (!acc.getUsername().equals(shipment.getCreatedBy())) {
                model.addAttribute("errMsg", "You can't edit this record");
                hasErrors = true;
            }
        }
        //end validation
        if (hasErrors) {
            loadData(model, false);
            return "shipments";
        }
        try {
            if (editMode) {
                shipmentService.updateShipment(shipment);
            } else {
                shipmentService.addNewShipment(shipment, acc.getUsername());
            }
            model.addAttribute("shipmentForm", new Shipment());
        } catch (Exception e) {
            log.error("Error processing shipment: {}", e.getMessage());
            model.addAttribute("errMsg", "An error occurred. Please try again.");
        }
        loadData(model, false);
        return "shipments";
    }


    @GetMapping("/edit/{id}")
    public String showEditForm(Model model,
                               @PathVariable("id") long id,
                               HttpSession session) {
        UserAccount acc = (UserAccount) session.getAttribute("loggedInUser");
        Shipment s = shipmentService.findById(id);
        if (s != null && s.getCreatedBy().equals(acc.getUsername())) {
            loadData(model, true);
            model.addAttribute("shipmentForm", s);
            return "shipments";
        }
        loadData(model, false);
        return "shipments";
    }

    @GetMapping("/delete/{id}")
    public String handleDelete(@PathVariable("id") long id,
                               HttpSession session,
                               Model model) {
        Shipment s = shipmentService.findById(id);
        UserAccount acc = (UserAccount) session.getAttribute("loggedInUser");
        if (s != null && s.getCreatedBy().equals(acc.getUsername())) {
            shipmentService.deleteShipment(id);
        }
        loadData(model, false);
        return "shipments";
    }


    @GetMapping("/approve/{id}")
    public String handleApprove(@PathVariable("id") long id, HttpSession session, Model model) {
        UserAccount acc = (UserAccount) session.getAttribute("loggedInUser");
        loadData(model, false);
        if (acc.getRole() == 2) {
            model.addAttribute("errMsg", "You can't do this function");
            return "shipments";
        }

        Shipment s = shipmentService.findById(id);
        if (s == null) {
            model.addAttribute("errMsg", "Not found shipment");
            return "shipments";
        }
        s.setApproved(true);
        shipmentService.updateShipment(s);
        loadData(model, false);
        return "shipments";
    }


    private void loadData(Model model, boolean editMode) {
        if (!model.containsAttribute("shipmentForm")) {
            model.addAttribute("shipmentForm", new Shipment());
        }
        model.addAttribute("shipmentList", shipmentService.findAll());
        model.addAttribute("editMode", editMode);
        model.addAttribute("customerList", customerService.findAllCustomers());
    }


}
