package com.amr.servicecalls.dto;

public class ServiceCallDto {

    private Long cadNumber = -1L;

    private Long dupCadNumber = -1L;

    private String pdIncidentReport = "";

    private String receivedDatetime;

    private String entryDatetime;

    private String dispatchDatetime;

    private String enrouteDatetime;

    private String onsceneDatetime;

    private String closeDatetime;

    private String callTypeOriginal = "";

    private String callTypeOriginalDesc = "";

    private String callTypeOriginalNotes = "";

    private String callTypeFinal = "";

    private String callTypeFinalDesc = "";

    private String callTypeFinalNotes = "";

    private String priorityOriginal = "";

    private String priorityFinal = "";

    private String agency = "";

    private String disposition = "";

    private String onviewFlag = "";

    private String sensitiveCall = "";

    private String intersectionName = "";

    private String intersectionId = "";

    private String intersectionPoint = "";

    private String supervisorDistrict = "";

    private String analysisNeighborhood = "";

    private String policeDistrict = "";

    private String dataAsOf;

    private String dataUpdatedAt;

    private String dataLoadedAt;

    private String sourceFilename = "";

    public Long getCadNumber() {
        return cadNumber;
    }

    public void setCadNumber(Long cadNumber) {
        this.cadNumber = cadNumber;
    }

    public Long getDupCadNumber() {
        return dupCadNumber;
    }

    public void setDupCadNumber(Long dupCadNumber) {
        this.dupCadNumber = dupCadNumber;
    }

    public String getPdIncidentReport() {
        return pdIncidentReport;
    }

    public void setPdIncidentReport(String pdIncidentReport) {
        this.pdIncidentReport = pdIncidentReport;
    }

    public String getReceivedDatetime() {
        return receivedDatetime;
    }

    public void setReceivedDatetime(String receivedDatetime) {
        this.receivedDatetime = receivedDatetime;
    }

    public String getEntryDatetime() {
        return entryDatetime;
    }

    public void setEntryDatetime(String entryDatetime) {
        this.entryDatetime = entryDatetime;
    }

    public String getDispatchDatetime() {
        return dispatchDatetime;
    }

    public void setDispatchDatetime(String dispatchDatetime) {
        this.dispatchDatetime = dispatchDatetime;
    }

    public String getEnrouteDatetime() {
        return enrouteDatetime;
    }

    public void setEnrouteDatetime(String enrouteDatetime) {
        this.enrouteDatetime = enrouteDatetime;
    }

    public String getOnsceneDatetime() {
        return onsceneDatetime;
    }

    public void setOnsceneDatetime(String onsceneDatetime) {
        this.onsceneDatetime = onsceneDatetime;
    }

    public String getCloseDatetime() {
        return closeDatetime;
    }

    public void setCloseDatetime(String closeDatetime) {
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

    public String getDataAsOf() {
        return dataAsOf;
    }

    public void setDataAsOf(String dataAsOf) {
        this.dataAsOf = dataAsOf;
    }

    public String getDataUpdatedAt() {
        return dataUpdatedAt;
    }

    public void setDataUpdatedAt(String dataUpdatedAt) {
        this.dataUpdatedAt = dataUpdatedAt;
    }

    public String getDataLoadedAt() {
        return dataLoadedAt;
    }

    public void setDataLoadedAt(String dataLoadedAt) {
        this.dataLoadedAt = dataLoadedAt;
    }

    public String getSourceFilename() {
        return sourceFilename;
    }

    public void setSourceFilename(String sourceFilename) {
        this.sourceFilename = sourceFilename;
    }

}
