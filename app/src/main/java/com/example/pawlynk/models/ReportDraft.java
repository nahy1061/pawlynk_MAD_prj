package com.example.pawlynk.models;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Mutable carrier that travels between the four report-wizard steps
 * via explicit Intent extras (decision D18).
 */
public class ReportDraft implements Serializable {

    private static final long serialVersionUID = 1L;

    private String email;
    private String role;
    private int photoCount;
    private String species = "";
    private String speciesOther = "";
    private final ArrayList<String> conditions = new ArrayList<>();
    private String urgency = "";
    private String description = "";
    private String location = "";

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public int getPhotoCount() {
        return photoCount;
    }

    public void setPhotoCount(int photoCount) {
        this.photoCount = photoCount;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getSpeciesOther() {
        return speciesOther;
    }

    public void setSpeciesOther(String speciesOther) {
        this.speciesOther = speciesOther;
    }

    public ArrayList<String> getConditions() {
        return conditions;
    }

    public String getUrgency() {
        return urgency;
    }

    public void setUrgency(String urgency) {
        this.urgency = urgency;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    /** Display name for the species (uses the free-text field for "Other"). */
    public String getSpeciesDisplay() {
        if ("Other".equals(species) && speciesOther != null && !speciesOther.isEmpty()) {
            return speciesOther;
        }
        return species;
    }

    /** Primary condition label, used in card titles like "Injured Dog - F-7". */
    public String getPrimaryCondition() {
        return conditions.isEmpty() ? "" : conditions.get(0);
    }
}
