package com.amr.servicecalls.service;

import java.util.List;

import com.amr.servicecalls.dto.ServiceCallDto;
import com.amr.servicecalls.dto.ServiceCallRealtimeDto;

public interface ServiceCallService {

    public List<ServiceCallDto> getServiceCalls();
 
    public ServiceCallDto getServiceCall(Long id);

    public ServiceCallDto createServiceCall(ServiceCallDto serviceCallDto);

    public List<ServiceCallRealtimeDto> getServiceCallsRealtime();

    public ServiceCallRealtimeDto getServiceCallRealtime(Long id);

    public ServiceCallRealtimeDto createServiceCallRealtime(ServiceCallRealtimeDto serviceCallRealtimeDto);

}
