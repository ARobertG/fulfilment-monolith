package com.fulfilment.application.monolith.warehouses.domain.usecases;

import com.fulfilment.application.monolith.warehouses.domain.models.Location;
import com.fulfilment.application.monolith.warehouses.domain.models.Warehouse;
import com.fulfilment.application.monolith.warehouses.domain.ports.CreateWarehouseOperation;
import com.fulfilment.application.monolith.warehouses.domain.ports.LocationResolver;
import com.fulfilment.application.monolith.warehouses.domain.ports.WarehouseStore;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.LocalDateTime;

@ApplicationScoped
public class CreateWarehouseUseCase
        implements CreateWarehouseOperation {


  private final WarehouseStore warehouseStore;
  private final LocationResolver locationResolver;


  public CreateWarehouseUseCase(
          WarehouseStore warehouseStore,
          LocationResolver locationResolver) {

    this.warehouseStore = warehouseStore;
    this.locationResolver = locationResolver;
  }


  @Override
  public void create(Warehouse warehouse) {


    // 1. Business unit uniqueness

    if(warehouseStore.findByBusinessUnitCode(
            warehouse.businessUnitCode) != null){

      throw new IllegalArgumentException(
              "Business unit already exists"
      );
    }



    // 2. Validate location

    Location location =
            locationResolver.resolveByIdentifier(
                    warehouse.location
            );



    // 3. Validate stock

    if(warehouse.stock > warehouse.capacity){

      throw new IllegalArgumentException(
              "Stock cannot exceed capacity"
      );
    }



    var warehouses =
            warehouseStore.getAll();



    // 4. Validate maximum warehouses

    long warehouseCount =
            warehouses.stream()
                    .filter(w ->
                            w.location.equals(
                                    warehouse.location))
                    .count();


    if(warehouseCount >= location.maxNumberOfWarehouses){

      throw new IllegalArgumentException(
              "Maximum warehouses reached for location"
      );
    }



    // 5. Validate total capacity

    int currentCapacity =
            warehouses.stream()
                    .filter(w ->
                            w.location.equals(
                                    warehouse.location))
                    .mapToInt(w -> w.capacity)
                    .sum();


    if(currentCapacity + warehouse.capacity >
            location.maxCapacity){

      throw new IllegalArgumentException(
              "Location capacity exceeded"
      );
    }



    warehouse.createdAt =
            LocalDateTime.now();


    warehouseStore.create(warehouse);
  }
}