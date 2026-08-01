package com.fulfilment.application.monolith.warehouses.domain.models;

public class WarehouseFulfilment {

    public String storeId;

    public String warehouseId;

    public String productId;

    public WarehouseFulfilment(
            String storeId,
            String warehouseId,
            String productId) {

        this.storeId = storeId;
        this.warehouseId = warehouseId;
        this.productId = productId;
    }
}