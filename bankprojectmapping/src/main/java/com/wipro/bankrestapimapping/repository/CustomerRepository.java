package com.wipro.bankrestapimapping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wipro.bankrestapimapping.entity.customer;


@Repository
public interface CustomerRepository extends JpaRepository<customer,Long> {

}
