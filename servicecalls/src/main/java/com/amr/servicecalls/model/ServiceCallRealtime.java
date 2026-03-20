package com.amr.servicecalls.model;

import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amr.servicecalls.dto.ServiceCallRealtimeDto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SERVICE_CALL_REALTIME")
public class ServiceCallRealtime {

    private static final Logger logger = LoggerFactory.getLogger(ServiceCallRealtime.class);

    @Id
    @Column(name = "id", updatable = false, nullable = false)
    private Long id = -1L;

    @Column(name = "cadNumber")
    private Long cadNumber = -1L;

    @Column(name = "receivedDatetime")
    private LocalDateTime receivedDatetime;

    @Column(name = "entryDatetime")
    private LocalDateTime entryDatetime;

    @Column(name = "dispatchDatetime")
    private LocalDateTime dispatchDatetime;

    @Column(name = "enrouteDatetime")
    private LocalDateTime enrouteDatetime;

    @Column(name = "onsceneDatetime")
    private LocalDateTime onsceneDatetime;

    @Column(name = "closeDatetime")
    private LocalDateTime closeDatetime;

    @Column(name = "callTypeOriginal")
    private String callTypeOriginal = "";

    @Column(name = "callTypeOriginalDesc")
    private String callTypeOriginalDesc = "";

    @Column(name = "callTypeOriginalNotes")
    private String callTypeOriginalNotes = "";

    @Column(name = "callTypeFinal")
    private String callTypeFinal = "";

    @Column(name = "callTypeFinalDesc")
    private String callTypeFinalDesc = "";

    @Column(name = "callTypeFinalNotes")
    private String callTypeFinalNotes = "";

    @Column(name = "priorityOriginal")
    private String priorityOriginal = "";

    @Column(name = "priorityFinal")
    private String priorityFinal = "";

    @Column(name = "agency")
    private String agency = "";

    @Column(name = "disposition")
    private String disposition = "";

    @Column(name = "onviewFlag")
    private String onviewFlag = "";

    @Column(name = "sensitiveCall")
    private String sensitiveCall = "";

    @Column(name = "intersectionName")
    private String intersectionName = "";

    @Column(name = "intersectionId")
    private String intersectionId = "";

    @Column(name = "intersectionPoint")
    private String intersectionPoint = "";

    @Column(name = "supervisorDistrict")
    private String supervisorDistrict = "";

    @Column(name = "analysisNeighborhood")
    private String analysisNeighborhood = "";

    @Column(name = "policeDistrict")
    private String policeDistrict = "";

    @Column(name = "callLastUpdatedAt")
    private LocalDateTime callLastUpdatedAt;

    @Column(name = "dataAsOf")
    private LocalDateTime dataAsOf;

    @Column(name = "dataLoadedAt")
    private LocalDateTime dataLoadedAt;

    static final DateTimeFormatter fDateTime = DateTimeFormatter.ofPattern("yyyy/MM/dd hh:mm:ss a");

    public ServiceCallRealtime() {
        super();
    }

    public ServiceCallRealtime(ServiceCallRealtimeDto dto) {
        this.id = dto.getId();
        this.cadNumber = dto.getCadNumber();
        if(dto.getReceivedDatetime() != null)
            this.receivedDatetime = LocalDateTime.parse(dto.getReceivedDatetime(), fDateTime);
        if(dto.getEntryDatetime() != null)
            this.entryDatetime = LocalDateTime.parse(dto.getEntryDatetime(), fDateTime);
        if(dto.getDispatchDatetime() != null)
            this.dispatchDatetime = LocalDateTime.parse(dto.getDispatchDatetime(), fDateTime);
        if(dto.getEnrouteDatetime() != null)
            this.enrouteDatetime = LocalDateTime.parse(dto.getEnrouteDatetime(), fDateTime);
        if(dto.getOnsceneDatetime() != null)
            this.onsceneDatetime = LocalDateTime.parse(dto.getOnsceneDatetime(), fDateTime);
        if(dto.getCloseDatetime() != null)
            this.closeDatetime = LocalDateTime.parse(dto.getCloseDatetime(), fDateTime);
        this.callTypeOriginal = dto.getCallTypeOriginal();
        this.callTypeOriginalDesc = dto.getCallTypeOriginalDesc();
        this.callTypeOriginalNotes = dto.getCallTypeFinalNotes();
        this.callTypeFinal = dto.getCallTypeFinal();
        this.callTypeFinalDesc = dto.getCallTypeFinalDesc();
        this.callTypeFinalNotes = dto.getCallTypeFinalNotes();
        this.priorityOriginal = dto.getPriorityOriginal();
        this.priorityFinal = dto.getPriorityFinal();
        this.agency = dto.getAgency();
        this.disposition = dto.getDisposition();
        this.onviewFlag = dto.getOnviewFlag();
        this.sensitiveCall = dto.getSensitiveCall();
        this.intersectionName = dto.getIntersectionName();
        this.intersectionId = dto.getIntersectionId();
        this.intersectionPoint = dto.getIntersectionPoint();
        this.supervisorDistrict = dto.getSupervisorDistrict();
        this.analysisNeighborhood = dto.getAnalysisNeighborhood();
        this.policeDistrict = dto.getPoliceDistrict();
        if(dto.getCallLastUpdatedAt() != null)
            this.callLastUpdatedAt = LocalDateTime.parse(dto.getCallLastUpdatedAt(), fDateTime);
        if(dto.getDataAsOf() != null)
            this.dataAsOf = LocalDateTime.parse(dto.getDataAsOf(), fDateTime);
        if(dto.getDataLoadedAt() != null)
            this.dataLoadedAt = LocalDateTime.parse(dto.getDataLoadedAt(), fDateTime);
     
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCadNumber() {
        return cadNumber;
    }

    public void setCadNumber(Long cadNumber) {
        this.cadNumber = cadNumber;
    }

    public LocalDateTime getReceivedDatetime() {
        return receivedDatetime;
    }

    public void setReceivedDatetime(LocalDateTime receivedDatetime) {
        this.receivedDatetime = receivedDatetime;
    }

    public LocalDateTime getEntryDatetime() {
        return entryDatetime;
    }

    public void setEntryDatetime(LocalDateTime entryDatetime) {
        this.entryDatetime = entryDatetime;
    }

    public LocalDateTime getDispatchDatetime() {
        return dispatchDatetime;
    }

    public void setDispatchDatetime(LocalDateTime dispatchDatetime) {
        this.dispatchDatetime = dispatchDatetime;
    }

    public LocalDateTime getEnrouteDatetime() {
        return enrouteDatetime;
    }

    public void setEnrouteDatetime(LocalDateTime enrouteDatetime) {
        this.enrouteDatetime = enrouteDatetime;
    }

    public LocalDateTime getOnsceneDatetime() {
        return onsceneDatetime;
    }

    public void setOnsceneDatetime(LocalDateTime onsceneDatetime) {
        this.onsceneDatetime = onsceneDatetime;
    }

    public LocalDateTime getCloseDatetime() {
        return closeDatetime;
    }

    public void setCloseDatetime(LocalDateTime closeDatetime) {
        this.closeDatetime = closeDatetime;
    }

    public String getCallTypeOriginal() {
        return callTypeOriginal;
    }

    public void setCallTypeOriginal(String callTypeOriginal) {
        this.callTypeOriginal = callTypeOriginal;
    }

    public String getCallTypeOriginalDesc() {
        return callTypeOriginalDesc;
    }

    public void setCallTypeOriginalDesc(String callTypeOriginalDesc) {
        this.callTypeOriginalDesc = callTypeOriginalDesc;
    }

    public String getCallTypeOriginalNotes() {
        return callTypeOriginalNotes;
    }

    public void setCallTypeOriginalNotes(String callTypeOriginalNotes) {
        this.callTypeOriginalNotes = callTypeOriginalNotes;
    }

    public String getCallTypeFinal() {
        return callTypeFinal;
    }

    public void setCallTypeFinal(String callTypeFinal) {
        this.callTypeFinal = callTypeFinal;
    }

    public String getCallTypeFinalDesc() {
        return callTypeFinalDesc;
    }

    public void setCallTypeFinalDesc(String callTypeFinalDesc) {
        this.callTypeFinalDesc = callTypeFinalDesc;
    }

    public String getCallTypeFinalNotes() {
        return callTypeFinalNotes;
    }

    public void setCallTypeFinalNotes(String callTypeFinalNotes) {
        this.callTypeFinalNotes = callTypeFinalNotes;
    }

    public String getPriorityOriginal() {
        return priorityOriginal;
    }

    public void setPriorityOriginal(String priorityOriginal) {
        this.priorityOriginal = priorityOriginal;
    }

    public String getPriorityFinal() {
        return priorityFinal;
    }

    public void setPriorityFinal(String priorityFinal) {
        this.priorityFinal = priorityFinal;
    }

    public String getAgency() {
        return agency;
    }

    public void setAgency(String agency) {
        this.agency = agency;
    }

    public String getDisposition() {
        return disposition;
    }

    public void setDisposition(String disposition) {
        this.disposition = disposition;
    }

    public String getOnviewFlag() {
        return onviewFlag;
    }

    public void setOnviewFlag(String onviewFlag) {
        this.onviewFlag = onviewFlag;
    }

    public String getSensitiveCall() {
        return sensitiveCall;
    }

    public void setSensitiveCall(String sensitiveCall) {
        this.sensitiveCall = sensitiveCall;
    }

    public String getIntersectionName() {
        return intersectionName;
    }

    public void setIntersectionName(String intersectionName) {
        this.intersectionName = intersectionName;
    }

    public String getIntersectionId() {
        return intersectionId;
    }

    public void setIntersectionId(String intersectionId) {
        this.intersectionId = intersectionId;
    }

    public String getIntersectionPoint() {
        return intersectionPoint;
    }

    public void setIntersectionPoint(String intersectionPoint) {
        this.intersectionPoint = intersectionPoint;
    }

    public String getSupervisorDistrict() {
        return supervisorDistrict;
    }

    public void setSupervisorDistrict(String supervisorDistrict) {
        this.supervisorDistrict = supervisorDistrict;
    }

    public String getAnalysisNeighborhood() {
        return analysisNeighborhood;
    }

    public void setAnalysisNeighborhood(String analysisNeighborhood) {
        this.analysisNeighborhood = analysisNeighborhood;
    }

    public String getPoliceDistrict() {
        return policeDistrict;
    }

    public void setPoliceDistrict(String policeDistrict) {
        this.policeDistrict = policeDistrict;
    }

    public LocalDateTime getCallLastUpdatedAt() {
        return callLastUpdatedAt;
    }

    public void setCallLastUpdatedAt(LocalDateTime callLastUpdatedAt) {
        this.callLastUpdatedAt = callLastUpdatedAt;
    }

    public LocalDateTime getDataAsOf() {
        return dataAsOf;
    }

    public void setDataAsOf(LocalDateTime dataAsOf) {
        this.dataAsOf = dataAsOf;
    }

    public LocalDateTime getDataLoadedAt() {
        return dataLoadedAt;
    }

    public void setDataLoadedAt(LocalDateTime dataLoadedAt) {
        this.dataLoadedAt = dataLoadedAt;
    }

    public ServiceCallRealtimeDto toDto() {
        ServiceCallRealtimeDto dto = new ServiceCallRealtimeDto();
        
        dto.setId(id);
        dto.setCadNumber(cadNumber);
        if(receivedDatetime != null)
            dto.setReceivedDatetime(receivedDatetime.format(fDateTime));
        if(entryDatetime != null)
            dto.setEntryDatetime(entryDatetime.format(fDateTime));
        if(dispatchDatetime != null)
            dto.setDispatchDatetime(dispatchDatetime.format(fDateTime));
        if(enrouteDatetime != null)
            dto.setEnrouteDatetime(enrouteDatetime.format(fDateTime));
        if(onsceneDatetime != null)
            dto.setOnsceneDatetime(onsceneDatetime.format(fDateTime));
        if(closeDatetime != null)
            dto.setCloseDatetime(closeDatetime.format(fDateTime));
        dto.setCallTypeOriginal(callTypeOriginal);
        dto.setCallTypeOriginalDesc(callTypeOriginalDesc);
        dto.setCallTypeOriginalNotes(callTypeOriginalNotes);
        dto.setCallTypeFinal(callTypeFinal);
        dto.setCallTypeFinalDesc(callTypeFinalDesc);
        dto.setCallTypeFinalNotes(callTypeFinalNotes);
        dto.setPriorityOriginal(priorityOriginal);
        dto.setPriorityFinal(priorityFinal);
        dto.setAgency(agency);
        dto.setDisposition(disposition);
        dto.setOnviewFlag(onviewFlag);
        dto.setSensitiveCall(sensitiveCall);
        dto.setIntersectionName(intersectionName);
        dto.setIntersectionId(intersectionId);
        dto.setIntersectionPoint(intersectionPoint);
        dto.setSupervisorDistrict(supervisorDistrict);
        dto.setAnalysisNeighborhood(analysisNeighborhood);
        dto.setPoliceDistrict(policeDistrict);
        if(callLastUpdatedAt != null)
            dto.setCallLastUpdatedAt(callLastUpdatedAt.format(fDateTime));
        if(dataAsOf != null)
            dto.setDataAsOf(dataAsOf.format(fDateTime));
        if(dataLoadedAt != null)
            dto.setDataLoadedAt(dataLoadedAt.format(fDateTime));

        return dto;
    }
    
    public void dumpDiff(ServiceCallRealtime serviceCall) { 
        Field[] fields = this.getClass().getDeclaredFields();
        for(Field field: fields) {
            String fieldName = field.getName();
            try {
                Object val = field.get(this);
                Object other = field.get(serviceCall);
                if(val.equals(other)) {
                    logger.debug("Same: "+fieldName+" = "+val.toString());
                } else {
                    logger.debug("Diff: "+fieldName+" = "+val.toString() +" <> "+other.toString());
                }
            } catch(Exception ex) {
                logger.error("Failed to dump object diff", ex);
            }
        }
    }
    
}
