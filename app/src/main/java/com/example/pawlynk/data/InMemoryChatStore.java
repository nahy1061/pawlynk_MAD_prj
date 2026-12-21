package com.example.pawlynk.data;

import android.content.Context;

import com.example.pawlynk.R;
import com.example.pawlynk.models.Case;
import com.example.pawlynk.models.Message;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * In-memory case chats (D20). A chat exists once a rescuer claims a case
 * (Active or Completed). First open seeds the sample thread from mockups
 * 19/30 so screenshots match; user-sent messages then append live.
 * No backend, no auto-replies.
 */
public final class InMemoryChatStore {

    private static final Map<String, List<Message>> THREADS = new HashMap<>();
    private static final Set<String> RATED_CASE_IDS = new HashSet<>();

    private InMemoryChatStore() {
    }

    /** Thread for a claimed case; seeds by current status on first open. */
    public static synchronized List<Message> getOrCreateThread(Context context, Case caseItem) {
        List<Message> thread = THREADS.get(caseItem.getCaseId());
        if (thread == null) {
            thread = seed(context, caseItem);
            THREADS.put(caseItem.getCaseId(), thread);
            return thread;
        }
        // Case advanced to Completed after the Active thread was seeded:
        // append the completion pill + message + rating block once.
        if (Case.STATUS_COMPLETED.equals(caseItem.getStatus()) && !hasCompletion(thread)) {
            thread.add(Message.system(context.getString(R.string.pill_rescue_completed)));
            thread.add(Message.incoming(context.getString(R.string.seed_msg_completed)));
            thread.add(Message.completion());
        }
        return thread;
    }

    public static synchronized void append(String caseId, Message message) {
        List<Message> thread = THREADS.get(caseId);
        if (thread != null) {
            thread.add(message);
        }
    }

    public static synchronized boolean isRated(String caseId) {
        return RATED_CASE_IDS.contains(caseId);
    }

    public static synchronized void markRated(String caseId) {
        RATED_CASE_IDS.add(caseId);
    }

    /** Reporter's chats: own cases a rescuer has claimed (Active or Completed). */
    public static synchronized List<Case> getChatsFor(String email) {
        List<Case> chats = new ArrayList<>();
        if (email == null) {
            return chats;
        }
        for (Case c : InMemoryCaseStore.getCasesForReporter(email)) {
            String status = c.getStatus();
            if (Case.STATUS_ACTIVE.equals(status) || Case.STATUS_COMPLETED.equals(status)) {
                chats.add(c);
            }
        }
        return chats;
    }

    /** Last line shown in the chat picker row (preview). */
    public static synchronized String lastPreview(Context context, String caseId) {
        List<Message> thread = THREADS.get(caseId);
        if (thread == null || thread.isEmpty()) {
            return "";
        }
        for (int i = thread.size() - 1; i >= 0; i--) {
            Message m = thread.get(i);
            if (m.kind != Message.KIND_SYSTEM && m.kind != Message.KIND_COMPLETION) {
                return m.text;
            }
        }
        return "";
    }

    private static boolean hasCompletion(List<Message> thread) {
        for (Message m : thread) {
            if (m.kind == Message.KIND_COMPLETION) {
                return true;
            }
        }
        return false;
    }

    private static List<Message> seed(Context context, Case caseItem) {
        List<Message> thread = new ArrayList<>();
        String rescuer = context.getString(R.string.rescuer_name);
        if (Case.STATUS_COMPLETED.equals(caseItem.getStatus())) {
            thread.add(Message.system(context.getString(R.string.pill_rescue_completed)));
            thread.add(Message.incoming(context.getString(R.string.seed_msg_completed)));
            thread.add(Message.completion());
        } else {
            thread.add(Message.system(
                    context.getString(R.string.pill_claimed_format, rescuer)));
            thread.add(Message.incoming(context.getString(R.string.seed_msg_in_1)));
            thread.add(Message.outgoing(context.getString(R.string.seed_msg_out_1)));
            thread.add(Message.incoming(context.getString(R.string.seed_msg_in_2)));
            thread.add(Message.system(context.getString(R.string.pill_status_progress)));
        }
        return thread;
    }
}
