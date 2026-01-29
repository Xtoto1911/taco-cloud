package com.example.taco_cloud.repository;

import com.example.taco_cloud.domain.TacoOrder;

public interface OrderRepository {
    TacoOrder save(TacoOrder order);
}
