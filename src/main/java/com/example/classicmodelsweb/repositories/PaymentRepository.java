package com.example.classicmodelsweb.repositories;

import com.example.classicmodelsweb.entities.Payment;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends PagingAndSortingRepository<Payment, Integer> {
}
