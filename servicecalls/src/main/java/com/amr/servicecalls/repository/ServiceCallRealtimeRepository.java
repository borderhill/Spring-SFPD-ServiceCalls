package com.amr.servicecalls.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.amr.servicecalls.model.ServiceCallRealtime;

@Repository
public interface ServiceCallRealtimeRepository extends JpaRepository<ServiceCallRealtime, Long>, JpaSpecificationExecutor<ServiceCallRealtime> {

}
