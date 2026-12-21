package com.example.pawlynk.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.pawlynk.R;
import com.example.pawlynk.data.InMemoryChatStore;
import com.example.pawlynk.models.Case;
import com.example.pawlynk.models.Message;

import java.util.List;

/**
 * Chat thread adapter (D20, mockup 19/30): system pills, in/out bubbles,
 * and the completion block with an interactive one-time rating card.
 * Another BaseAdapter for the A3 adapter + data-source evidence.
 */
public class MessageAdapter extends BaseAdapter {

    public interface OnRatingSubmittedListener {
        void onRatingSubmitted();
    }

    private final Context context;
    private final List<Message> thread;
    private final Case caseItem;
    private final OnRatingSubmittedListener listener;

    /** Stars picked in this session (0 = none yet). */
    private int selectedStars = 0;

    public MessageAdapter(Context context, List<Message> thread, Case caseItem,
                          OnRatingSubmittedListener listener) {
        this.context = context;
        this.thread = thread;
        this.caseItem = caseItem;
        this.listener = listener;
    }

    @Override
    public int getCount() {
        return thread.size();
    }

    @Override
    public Object getItem(int position) {
        return thread.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public int getViewTypeCount() {
        return 4;
    }

    @Override
    public int getItemViewType(int position) {
        return thread.get(position).kind;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Message message = thread.get(position);
        switch (message.kind) {
            case Message.KIND_SYSTEM:
                return bindSystem(convertView, parent, message);
            case Message.KIND_IN:
                return bindBubble(convertView, parent, message, R.layout.list_item_chat_in,
                        R.id.tv_bubble_in);
            case Message.KIND_OUT:
                return bindBubble(convertView, parent, message, R.layout.list_item_chat_out,
                        R.id.tv_bubble_out);
            default:
                return bindCompletion(convertView, parent);
        }
    }

    private View bindSystem(View convertView, ViewGroup parent, Message message) {
        View view = convertView != null ? convertView
                : LayoutInflater.from(context).inflate(R.layout.list_item_chat_system, parent, false);
        TextView pill = view.findViewById(R.id.tv_system_pill);
        pill.setText(message.text);
        return view;
    }

    private View bindBubble(View convertView, ViewGroup parent, Message message,
                            int layoutRes, int textRes) {
        View view = convertView != null ? convertView
                : LayoutInflater.from(context).inflate(layoutRes, parent, false);
        TextView bubble = view.findViewById(textRes);
        bubble.setText(message.text);
        return view;
    }

    private View bindCompletion(View convertView, ViewGroup parent) {
        View view = convertView != null ? convertView
                : LayoutInflater.from(context).inflate(R.layout.list_item_chat_completion,
                parent, false);

        boolean rated = InMemoryChatStore.isRated(caseItem.getCaseId());

        LinearLayout ratingContainer = view.findViewById(R.id.rating_container);
        TextView ratingDone = view.findViewById(R.id.tv_rating_done);
        ratingContainer.setVisibility(rated ? View.GONE : View.VISIBLE);
        ratingDone.setVisibility(rated ? View.VISIBLE : View.GONE);
        if (rated) {
            return view;
        }

        TextView title = view.findViewById(R.id.tv_rating_title);
        title.setText(context.getString(R.string.rating_title_format,
                context.getString(R.string.rescuer_name)));

        ImageView[] stars = {
                view.findViewById(R.id.star_1),
                view.findViewById(R.id.star_2),
                view.findViewById(R.id.star_3),
                view.findViewById(R.id.star_4),
                view.findViewById(R.id.star_5)
        };
        bindStars(stars, selectedStars);
        for (int i = 0; i < stars.length; i++) {
            final int pick = i + 1;
            stars[i].setOnClickListener(v -> {
                selectedStars = pick;
                bindStars(stars, selectedStars);
            });
        }

        Button submit = view.findViewById(R.id.btn_submit_rating);
        submit.setOnClickListener(v -> {
            if (selectedStars == 0) {
                selectedStars = 5;
                bindStars(stars, selectedStars);
            }
            InMemoryChatStore.markRated(caseItem.getCaseId());
            if (listener != null) {
                listener.onRatingSubmitted();
            }
        });
        return view;
    }

    private void bindStars(ImageView[] stars, int filled) {
        for (int i = 0; i < stars.length; i++) {
            stars[i].setImageResource(i < filled ? R.drawable.ic_star : R.drawable.ic_star_outline);
        }
    }
}
