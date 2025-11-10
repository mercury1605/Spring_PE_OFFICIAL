package org.spring_pe_official.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "shipments")
@NoArgsConstructor
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Shipment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;


    @Size(min = 5, max = 50, message = "5-50 characters")
    @Column(name = "goods_name")
    String goodName;


    @Min(value = 1, message = "1 <= weight <= 10000")
    @Max(value = 10000, message = "1 <= weight <= 10000")
    @Column(name = "weight")
    float weight;

    //link to customer
    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    @NotNull(message = "Customer is required")
    Customer customer;

    @Column(name = "created_by")
    String createdBy;


    @Column(name = "isApproved")
    boolean approved;

    @Column(name = "status")
    String status;

    @Column(name = "note")
    String note;

    @PrePersist
    public void prePersist() {
        if (this.weight < 50) {
            status = "Light";
        } else if (this.weight < 100) {
            status = "Medium";
        } else if (this.weight < 200) {
            status = "Heavy";
        } else {
            status = "Oversized";
        }
        this.approved = false;
    }


}
