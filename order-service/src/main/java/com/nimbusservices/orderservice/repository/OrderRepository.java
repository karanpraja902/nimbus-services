package com.nimbusservices.orderservice.repository;

import com.nimbusservices.orderservice.model.Order;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

/**
 * Order repository
 * 
 * @author Tapas Jena
 */
@Repository
public interface OrderRepository extends PagingAndSortingRepository<Order, Long> {
    
    //TODO: Implement data access logic

}
