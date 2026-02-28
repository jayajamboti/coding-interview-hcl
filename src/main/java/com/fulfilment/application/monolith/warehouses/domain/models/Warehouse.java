package com.fulfilment.application.monolith.warehouses.domain.models;
import jakarta.persistence.Version;


import java.time.LocalDateTime;

public class Warehouse {
  @Version
  public Long version;

  // unique identifier
  public String businessUnitCode;

  public String location;

  public Integer capacity;

  public Integer stock;

  public LocalDateTime createdAt;

  public LocalDateTime archivedAt;
}
