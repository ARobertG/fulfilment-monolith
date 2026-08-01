package com.fulfilment.application.monolith.warehouses.domain.usecases;

import com.fulfilment.application.monolith.warehouses.domain.models.WarehouseFulfilment;
import com.fulfilment.application.monolith.warehouses.domain.ports.WarehouseFulfilmentStore;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AssignWarehouseToProductUseCase {

    private final WarehouseFulfilmentStore store;

    public AssignWarehouseToProductUseCase(
            WarehouseFulfilmentStore store){

        this.store = store;
    }

    public void assign(
            String storeId,
            String warehouseId,
            String productId
    ){
        validateProductWarehouseLimit(
                storeId,
                productId
        );

        validateStoreWarehouseLimit(
                storeId
        );

        validateWarehouseProductLimit(
                warehouseId
        );

        store.create(
                new WarehouseFulfilment(
                        storeId,
                        warehouseId,
                        productId
                )
        );

    }

    private void validateProductWarehouseLimit(
            String storeId,
            String productId){

        if(store.countWarehousesForProductInStore(
                productId,
                storeId) >= 2){

            throw new IllegalArgumentException(
                    "Maximum 2 warehouses per product/store"
            );
        }
    }

    private void validateStoreWarehouseLimit(
            String storeId){

        if(store.countWarehousesForStore(
                storeId) >= 3){

            throw new IllegalArgumentException(
                    "Maximum 3 warehouses per store"
            );
        }
    }

    private void validateWarehouseProductLimit(
            String warehouseId){

        if(store.countProductsInWarehouse(
                warehouseId) >= 5){

            throw new IllegalArgumentException(
                    "Maximum 5 products per warehouse"
            );
        }
    }
}
