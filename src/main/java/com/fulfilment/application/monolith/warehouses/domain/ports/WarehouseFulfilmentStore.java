package com.fulfilment.application.monolith.warehouses.domain.ports;

import com.fulfilment.application.monolith.warehouses.domain.models.WarehouseFulfilment;

import java.util.List;

public interface WarehouseFulfilmentStore {

    List<WarehouseFulfilment> findAll();

    void create(
            WarehouseFulfilment fulfilment
    );

    long countWarehousesForProductInStore(
            String productId,
            String storeId
    );

    long countWarehousesForStore(
            String storeId
    );

    long countProductsInWarehouse(
            String warehouseId
    );

}