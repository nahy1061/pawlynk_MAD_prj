package com.example.pawlynk.activities;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pawlynk.R;
import com.example.pawlynk.adapters.CaseAdapter;
import com.example.pawlynk.adapters.MessageAdapter;
import com.example.pawlynk.data.InMemoryCaseStore;
import com.example.pawlynk.data.InMemoryChatStore;
import com.example.pawlynk.models.Case;
import com.example.pawlynk.models.Message;

import java.util.List;

/**
 * Private case chat (D20, mockup 19/30). Thread is seeded with the
 * sample conversation on first open; sent messages append live.
 * Completed cases end with the photo + one-time rating card (mockup 30).
 */
public class ChatActivity extends AppCompatActivity {

    private String caseId;
    private Case caseItem;
    private List<Message> thread;
    private MessageAdapter adapter;
    private ListView listView;
    private EditText input;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        caseId = getIntent().getStringExtra("case_id");
        caseItem = InMemoryCaseStore.getById(caseId);
        if (caseItem == null) {
            Toast.makeText(this, R.string.chat_no_case, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        findViewById(R.id.img_back).setOnClickListener(v -> finish());

        TextView subtitle = findViewById(R.id.tv_chat_subtitle);
        subtitle.setText(subtitleFor(caseItem));

        thread = InMemoryChatStore.getOrCreateThread(this, caseItem);

        listView = findViewById(R.id.list_messages);
        adapter = new MessageAdapter(this, thread, caseItem, () -> {
            Toast.makeText(this, R.string.rating_thanks, Toast.LENGTH_SHORT).show();
            adapter.notifyDataSetChanged();
            scrollToBottom();
        });
        listView.setAdapter(adapter);
        scrollToBottom();

        input = findViewById(R.id.edit_message);
        findViewById(R.id.btn_send).setOnClickListener(v -> send());
        input.setOnEditorActionListener((v, actionId, event) -> {
            send();
            return true;
        });
    }

    private void send() {
        String text = input.getText().toString().trim();
        if (text.isEmpty()) {
            return;
        }
        InMemoryChatStore.append(caseId, Message.outgoing(text));
        input.setText("");
        adapter.notifyDataSetChanged();
        scrollToBottom();
    }

    private void scrollToBottom() {
        listView.post(() -> {
            if (adapter.getCount() > 0) {
                listView.setSelection(adapter.getCount() - 1);
            }
        });
    }

    /** Mockup subtitle "Injured Dog - F-7": title cut at the location comma. */
    private String subtitleFor(Case c) {
        String title = CaseAdapter.buildTitle(c);
        int comma = title.indexOf(',');
        return comma > 0 ? title.substring(0, comma) : title;
    }
}
