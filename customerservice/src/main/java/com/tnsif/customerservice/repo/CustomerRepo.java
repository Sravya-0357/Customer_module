package com.tnsif.customerservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tnsif.customerservice.entity.Customer;

public interface CustomerRepo extends JpaRepository<Customer,Integer>
{

}
