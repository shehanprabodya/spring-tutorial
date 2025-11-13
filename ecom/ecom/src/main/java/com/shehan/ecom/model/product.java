package com.shehan.ecom.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class product {

    @Id
    private int id;
    private String name;
    private String brand;
    private BigDecimal price;
    private String category;
    private Date releseDate;
    private boolean available;
    private int quantity;



}
