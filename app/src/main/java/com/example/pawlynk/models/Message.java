package com.example.pawlynk.models;

/**
 * One entry in a case chat thread (D20). Kinds map 1:1 to the
 * MessageAdapter view types: centered system pill, incoming bubble,
 * outgoing bubble, or the completion block (photo + rating card).
 */
public class Message {

    public static final int KIND_SYSTEM = 0;
    public static final int KIND_IN = 1;
    public static final int KIND_OUT = 2;
    public static final int KIND_COMPLETION = 3;

    public final int kind;
    public final String text;

    private Message(int kind, String text) {
        this.kind = kind;
        this.text = text;
    }

    public static Message system(String text) {
        return new Message(KIND_SYSTEM, text);
    }

    public static Message incoming(String text) {
        return new Message(KIND_IN, text);
    }

    public static Message outgoing(String text) {
        return new Message(KIND_OUT, text);
    }

    /** Completion block: rescue photo placeholder + rating card (mockup 30). */
    public static Message completion() {
        return new Message(KIND_COMPLETION, "");
    }
}
