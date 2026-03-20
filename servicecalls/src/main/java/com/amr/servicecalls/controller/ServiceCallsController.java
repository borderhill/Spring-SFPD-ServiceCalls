package com.amr.servicecalls.controller;

import static org.springframework.http.ResponseEntity.ok;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.amr.servicecalls.dto.ServiceCallDto;
import com.amr.servicecalls.dto.ServiceCallRealtimeDto;
import com.amr.servicecalls.service.ServiceCallService;


@RestController
@RequestMapping(value = "/servicecalls")
public class ServiceCallsController {

    private static final Logger logger = LoggerFactory.getLogger(ServiceCallsController.class);

    @Autowired
    private ServiceCallService serviceCallService;
    
    @GetMapping(value = "{id}")
    @ResponseBody
    public ServiceCallDto getServiceCall(@PathVariable Long id) {

        logger.debug("getServiceCall "+id);
        ServiceCallDto serviceCall = serviceCallService.getServiceCall(id); 
        return serviceCall;
    }
    
    @GetMapping(value = "")
    @ResponseBody
    public List<ServiceCallDto> getAll(
            @RequestParam(value = "callTypeFinal", required = false) String category,
            @RequestParam(value = "policeDistrict", required = false) String incidentCategory
            ) {
        
        List<ServiceCallDto> serviceCalls = serviceCallService.getServiceCalls();
        logger.debug("serviceCalls count="+serviceCalls.size());
        return serviceCalls;
    }

    @PostMapping(value = {""})
    public ResponseEntity<ServiceCallDto> createServiceCall(
            @RequestBody ServiceCallDto serviceCall) {

        logger.debug("serviceCall data: " + serviceCall);
        if (serviceCall.getCadNumber() == null || serviceCall.getCadNumber() == -1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "cadNumber missing");
        }

        ServiceCallDto saved = serviceCallService.createServiceCall(serviceCall);
        return ok(saved);
    }
    

    @GetMapping("/realtime/{id}")
    @ResponseBody
    public ServiceCallRealtimeDto getServiceCallRealtime(@PathVariable Long id) {
        logger.debug("getServiceCall "+id);
        ServiceCallRealtimeDto serviceCall = serviceCallService.getServiceCallRealtime(id); 
        return serviceCall;
    }
    
    @GetMapping("/realtime")
    @ResponseBody
    public List<ServiceCallRealtimeDto> getAllRealtime(
            @RequestParam(value = "callTypeFinal", required = false) String category,
            @RequestParam(value = "policeDistrict", required = false) String incidentCategory
            ) {
        
        List<ServiceCallRealtimeDto> serviceCalls = serviceCallService.getServiceCallsRealtime();
        logger.debug("serviceCalls count="+serviceCalls.size());
        return serviceCalls;
    }

    @PostMapping("/realtime")
    public ResponseEntity<ServiceCallRealtimeDto> createServiceCallRealtime(
            @RequestBody ServiceCallRealtimeDto serviceCallRealtime) {
        logger.debug("serviceCall data: " + serviceCallRealtime);
        if (serviceCallRealtime.getCadNumber() == null || serviceCallRealtime.getCadNumber() == -1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "cadNumber missing");
        }

        try {
            ServiceCallRealtimeDto saved = serviceCallService.createServiceCallRealtime(serviceCallRealtime);
            return ok(saved);
        } catch(jakarta.persistence.RollbackException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,  "Failed constraints", ex);
        }

    }

}
