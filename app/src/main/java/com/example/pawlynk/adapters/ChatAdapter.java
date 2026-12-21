package com.example.pawlynk.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.pawlynk.R;
import com.example.pawlynk.data.InMemoryChatStore;
import com.example.pawlynk.models.Case;

import java.util.List;

/** Chat picker rows (mockup 32 list state): rescuer, case, last message. */
public class ChatAdapter extends BaseAdapter {

    private final Context context;
    private final List<Case> chats;

    public ChatAdapter(Context context, List<Case> chats) {
        this.context = context;
        this.chats = chats;
    }

    @Override
    public int getCount() {
        return chats.size();
    }

    @Override
    public Object getItem(int position) {
        return chats.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = convertView != null ? convertView
                : LayoutInflater.from(context).inflate(R.layout.list_item_chat, parent, false);

        Case c = chats.get(position);

        TextView tvName = view.findViewById(R.id.tv_chat_row_name);
        TextView tvTitle = view.findViewById(R.id.tv_chat_row_title);
        TextView tvPreview = view.findViewById(R.id.tv_chat_row_preview);

        tvName.setText(context.getString(R.string.rescuer_name));
        tvTitle.setText(CaseAdapter.buildTitle(c));
        tvPreview.setText(InMemoryChatStore.lastPreview(context, c.getCaseId()));
        return view;
    }
}
