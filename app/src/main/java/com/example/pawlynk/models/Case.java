package com.example.pawlynk.models;

import java.util.List;

public class Case {

    public static final String STATUS_PENDING = "Pending";
    public static final String STATUS_ACTIVE = "Active";
    public static final String STATUS_COMPLETED = "Completed";
    public static final String STATUS_CANCELLED = "Cancelled";
    public static final String STATUS_ANIMAL_NOT_FOUND = "Animal Not Found";

    private final String caseId;
    private final String reporterEmail;
    private final String species;
    private final String speciesOther;
    private final List<String> conditionTags;
    private final String urgency;
    private final String description;
    private final String location;
    private final int photoCount;
    private String status;
    private final long createdAt;

    public Case(String caseId, String reporterEmail, String species, String speciesOther,
                List<String> conditionTags, String urgency, String description,
                String location, int photoCount, long createdAt) {
        this.caseId = caseId;
        this.reporterEmail = reporterEmail;
        this.species = species;
        this.speciesOther = speciesOther;
        this.conditionTags = conditionTags;
        this.urgency = urgency;
        this.description = description;
        this.location = location;
        this.photoCount = photoCount;
        this.status = STATUS_PENDING;
        this.createdAt = createdAt;
    }

    public String getCaseId() {
        return caseId;
    }

    public String getReporterEmail() {
        return reporterEmail;
    }

    public String getSpecies() {
        return species;
    }

    public String getSpeciesOther() {
        return speciesOther;
    }

    public List<String> getConditionTags() {
        return conditionTags;
    }

    public String getUrgency() {
        return urgency;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public int getPhotoCount() {
        return photoCount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public long getCreatedAt() {
        return createdAt;
    }
}
