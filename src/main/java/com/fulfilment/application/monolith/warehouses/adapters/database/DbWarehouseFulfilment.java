package com.fulfilment.application.monolith.warehouses.adapters.database;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="warehouse_fulfilment")
public class DbWarehouseFulfilment {


    @Id
    @GeneratedValue
    public Long id;


    public String storeId;


    public String warehouseId;


    public String productId;


}