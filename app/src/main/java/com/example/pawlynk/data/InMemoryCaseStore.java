package com.example.pawlynk.data;

import com.example.pawlynk.models.Case;
import com.example.pawlynk.models.ReportDraft;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class InMemoryCaseStore {

    private static final List<Case> CASES = new ArrayList<>();
    private static int nextId = 1001;

    private InMemoryCaseStore() {
    }

    public static synchronized Case add(String reporterEmail, String species, String speciesOther,
                                        List<String> conditionTags, String urgency,
                                        String description, String location, int photoCount) {
        String caseId = "PW-" + (nextId++);
        Case c = new Case(caseId, reporterEmail, species, speciesOther, conditionTags,
                urgency, description, location, photoCount, System.currentTimeMillis());
        CASES.add(c);
        return c;
    }

    /** Convenience overload used by the report wizard (D18). */
    public static synchronized Case add(ReportDraft draft) {
        return add(draft.getEmail(), draft.getSpecies(), draft.getSpeciesOther(),
                new ArrayList<>(draft.getConditions()), draft.getUrgency(),
                draft.getDescription(), draft.getLocation(), draft.getPhotoCount());
    }

    public static synchronized Case getById(String caseId) {
        if (caseId != null) {
            for (Case c : CASES) {
                if (caseId.equals(c.getCaseId())) {
                    return c;
                }
            }
        }
        return null;
    }

    /**
     * Duplicate check for the report wizard (REP-23). Proximity is simulated:
     * with no backend/GPS every open case counts as "within 200 m", but the
     * 6-hour window is real (decision D18).
     */
    public static synchronized Case findRecentOpenCase() {
        long cutoff = System.currentTimeMillis() - 6L * 60 * 60 * 1000;
        for (Case c : CASES) {
            boolean open = Case.STATUS_PENDING.equals(c.getStatus())
                    || Case.STATUS_ACTIVE.equals(c.getStatus());
            if (open && c.getCreatedAt() >= cutoff) {
                return c;
            }
        }
        return null;
    }

    public static synchronized List<Case> getCasesForReporter(String email) {
        List<Case> result = new ArrayList<>();
        if (email != null) {
            for (Case c : CASES) {
                if (email.equals(c.getReporterEmail())) {
                    result.add(c);
                }
            }
        }
        Collections.sort(result, new Comparator<Case>() {
            @Override
            public int compare(Case a, Case b) {
                return Long.compare(b.getCreatedAt(), a.getCreatedAt());
            }
        });
        return result;
    }

    public static synchronized int countReportedBy(String email) {
        return getCasesForReporter(email).size();
    }

    public static synchronized int countRescuedBy(String email) {
        int count = 0;
        for (Case c : getCasesForReporter(email)) {
            if (Case.STATUS_COMPLETED.equals(c.getStatus())) {
                count++;
            }
        }
        return count;
    }
}
