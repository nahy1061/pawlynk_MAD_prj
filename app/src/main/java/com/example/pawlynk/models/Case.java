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
    private String species;
    private String speciesOther;
    private final List<String> conditionTags;
    private String urgency;
    private String description;
    private String location;
    private int photoCount;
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

    // --- Editable fields (report edit screen, D19) ---

    public void setSpecies(String species) {
        this.species = species;
    }

    public void setSpeciesOther(String speciesOther) {
        this.speciesOther = speciesOther;
    }

    public void setConditionTags(List<String> conditionTags) {
        this.conditionTags.clear();
        this.conditionTags.addAll(conditionTags);
    }

    public void setUrgency(String urgency) {
        this.urgency = urgency;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setPhotoCount(int photoCount) {
        this.photoCount = photoCount;
    }
}
