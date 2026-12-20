package com.example.pawlynk.data;

import com.example.pawlynk.models.Case;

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
                                        List<String> conditionTags, String urgency, String description) {
        String caseId = "PW-" + (nextId++);
        Case c = new Case(caseId, reporterEmail, species, speciesOther, conditionTags,
                urgency, description, System.currentTimeMillis());
        CASES.add(c);
        return c;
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
