package com.dhruv.webhook.repository;

import com.dhruv.webhook.entity.Delivery;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {

}
