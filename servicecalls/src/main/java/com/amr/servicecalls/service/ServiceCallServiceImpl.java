package com.amr.servicecalls.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.amr.servicecalls.dto.ServiceCallDto;
import com.amr.servicecalls.dto.ServiceCallRealtimeDto;
import com.amr.servicecalls.model.ServiceCall;
import com.amr.servicecalls.model.ServiceCallRealtime;
import com.amr.servicecalls.repository.ServiceCallRealtimeRepository;
import com.amr.servicecalls.repository.ServiceCallRepository;

@Service
public class ServiceCallServiceImpl implements ServiceCallService {

    private static final Logger logger = LoggerFactory.getLogger(ServiceCallServiceImpl.class);

    @Autowired
    ServiceCallRepository serviceCallRepository;

    @Autowired
    ServiceCallRealtimeRepository serviceCallRealtimeRepository;

    @Override
    public List<ServiceCallDto> getServiceCalls() {
        logger.debug("Find all service calls");
        List<ServiceCall> serviceCalls = serviceCallRepository.findAll();
        
        List<ServiceCallDto> serviceCallDtos = new ArrayList<ServiceCallDto>();
        for(ServiceCall call: serviceCalls) {
            serviceCallDtos.add(call.toDto());
        }

        logger.debug("Total service calls: "+serviceCallDtos.size());
        return serviceCallDtos;
    }

    @Override
    public ServiceCallDto getServiceCall(Long id) {
        Optional<ServiceCall> serviceCall = serviceCallRepository.findById(id);
        if(serviceCall != null) {
            return serviceCall.get().toDto();
        }
        return null;
    }

    @Override
    public ServiceCallDto createServiceCall(ServiceCallDto serviceCallDto) {
        if(serviceCallRepository.existsById(serviceCallDto.getCadNumber())) {
            Optional<ServiceCall> existingServiceCall = serviceCallRepository.findById(serviceCallDto.getCadNumber());
            if(existingServiceCall != null) {
                existingServiceCall.get().dumpDiff(new ServiceCall(serviceCallDto));
                return existingServiceCall.get().toDto();
            }
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ServiceCall already exists for "+serviceCallDto.getCadNumber());
        }
        ServiceCall saved = serviceCallRepository.save(new ServiceCall(serviceCallDto));
        return saved.toDto();
    }
    
    @Override
    public List<ServiceCallRealtimeDto> getServiceCallsRealtime() {
        List<ServiceCallRealtime> serviceCallRealtimes = serviceCallRealtimeRepository.findAll();
        
        List<ServiceCallRealtimeDto> serviceCallRealtimeDtos = new ArrayList<ServiceCallRealtimeDto>();
        for(ServiceCallRealtime call: serviceCallRealtimes) {
            serviceCallRealtimeDtos.add(call.toDto());
        }

        return serviceCallRealtimeDtos;
    }

    @Override
    public ServiceCallRealtimeDto getServiceCallRealtime(Long id) {
        Optional<ServiceCallRealtime> serviceCallRealtime = serviceCallRealtimeRepository.findById(id);
        if(serviceCallRealtime != null) {
            return serviceCallRealtime.get().toDto();
        }
        return null;
    }

    @Override
    public ServiceCallRealtimeDto createServiceCallRealtime(ServiceCallRealtimeDto serviceCallRealtimeDto) {
        if(serviceCallRealtimeRepository.existsById(serviceCallRealtimeDto.getCadNumber())) {
            Optional<ServiceCallRealtime> existingServiceCallRealtime = serviceCallRealtimeRepository.findById(serviceCallRealtimeDto.getCadNumber());
            if(existingServiceCallRealtime != null) {
                existingServiceCallRealtime.get().dumpDiff(new ServiceCallRealtime(serviceCallRealtimeDto));
                return existingServiceCallRealtime.get().toDto();
            }
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ServiceCall already exists for "+serviceCallRealtimeDto.getCadNumber());
        }
        ServiceCallRealtime saved = serviceCallRealtimeRepository.save(new ServiceCallRealtime(serviceCallRealtimeDto));
        return saved.toDto();
    }

}
