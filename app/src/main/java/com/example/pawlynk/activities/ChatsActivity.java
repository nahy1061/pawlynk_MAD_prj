package com.example.pawlynk.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pawlynk.R;
import com.example.pawlynk.adapters.ChatAdapter;
import com.example.pawlynk.data.InMemoryChatStore;
import com.example.pawlynk.models.Case;

import java.util.List;

/**
 * Chat picker (D20, mockup 32): empty state when no claimed cases,
 * opens the single chat directly, list when several exist.
 */
public class ChatsActivity extends AppCompatActivity {

    private String email;
    private String role;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chats);

        email = getIntent().getStringExtra("email");
        role = getIntent().getStringExtra("role");

        findViewById(R.id.img_back).setOnClickListener(v -> finish());

        List<Case> chats = InMemoryChatStore.getChatsFor(email);

        if (chats.isEmpty()) {
            findViewById(R.id.list_chats).setVisibility(View.GONE);
            findViewById(R.id.empty_state).setVisibility(View.VISIBLE);
            findViewById(R.id.btn_report_a_stray).setOnClickListener(v -> {
                Intent intent = new Intent(this, ReportStep1Activity.class);
                intent.putExtra("email", email);
                intent.putExtra("role", role);
                startActivity(intent);
            });
            return;
        }

        if (chats.size() == 1) {
            openChat(chats.get(0).getCaseId());
            finish();
            return;
        }

        findViewById(R.id.empty_state).setVisibility(View.GONE);
        ListView list = findViewById(R.id.list_chats);
        list.setAdapter(new ChatAdapter(this, chats));
        list.setOnItemClickListener((parent, view, position, id) ->
                openChat(chats.get(position).getCaseId()));
    }

    private void openChat(String caseId) {
        Intent intent = new Intent(this, ChatActivity.class);
        intent.putExtra("case_id", caseId);
        startActivity(intent);
    }
}
