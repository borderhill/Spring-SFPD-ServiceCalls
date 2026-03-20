package com.amr.servicecalls.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.amr.servicecalls.model.ServiceCall;

@Repository
public interface ServiceCallRepository extends JpaRepository<ServiceCall, Long>, JpaSpecificationExecutor<ServiceCall> {

}
