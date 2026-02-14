package com.app.innochat.adapters;



import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.yourapplication.R;
import com.yourapplication.models.Chat;
import com.yourapplication.utils.ImageUtils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ChatViewHolder> {

    private final List<Chat> chatList;
    private final Context context;
    private final ChatClickListener listener;
    private final SimpleDateFormat timeFormat;

    public interface ChatClickListener {
        void onChatClick(Chat chat, int position);
        void onChatLongClick(Chat chat, int position);
    }

    public ChatAdapter(Context context, List<Chat> chatList, ChatClickListener listener) {
        this.context = context;
        this.chatList = chatList;
        this.listener = listener;
        this.timeFormat = new SimpleDateFormat("h:mm a", Locale.getDefault());
    }

    @NonNull
    @Override
    public ChatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_chat, parent, false);
        return new ChatViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChatViewHolder holder, int position) {
        Chat chat = chatList.get(position);

        // Set basic chat info
        holder.tvChatName.setText(chat.getChatName());
        holder.tvLastMessage.setText(chat.getLastMessage());

        // Format and set timestamp
        if (chat.getLastMessageTime() > 0) {
            String formattedTime = timeFormat.format(new Date(chat.getLastMessageTime()));
            holder.tvTime.setText(formattedTime);
            holder.tvTime.setVisibility(View.VISIBLE);
        } else {
            holder.tvTime.setVisibility(View.GONE);
        }

        // Set unread message count
        if (chat.getUnreadCount() > 0) {
            holder.tvUnreadCount.setText(String.valueOf(chat.getUnreadCount()));
            holder.tvUnreadCount.setVisibility(View.VISIBLE);
        } else {
            holder.tvUnreadCount.setVisibility(View.GONE);
        }

        // Load profile image
        if (chat.getProfileImageUrl() != null && !chat.getProfileImageUrl().isEmpty()) {
            ImageUtils.loadCircularImage(context, chat.getProfileImageUrl(), holder.ivProfilePic);
        } else {
            holder.ivProfilePic.setImageResource(R.drawable.ic_default_profile);
        }

        // Set click listeners
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onChatClick(chat, holder.getAdapterPosition());
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (listener != null) {
                listener.onChatLongClick(chat, holder.getAdapterPosition());
                return true;
            }
            return false;
        });
    }

    @Override
    public int getItemCount() {
        return chatList != null ? chatList.size() : 0;
    }

    public void updateChats(List<Chat> newChats) {
        this.chatList.clear();
        this.chatList.addAll(newChats);
        notifyDataSetChanged();
    }

    public static class ChatViewHolder extends RecyclerView.ViewHolder {
        ImageView ivProfilePic;
        TextView tvChatName;
        TextView tvLastMessage;
        TextView tvTime;
        TextView tvUnreadCount;

        public ChatViewHolder(@NonNull View itemView) {
            super(itemView);
            ivProfilePic = itemView.findViewById(R.id.iv_profile_pic);
            tvChatName = itemView.findViewById(R.id.tv_chat_name);
            tvLastMessage = itemView.findViewById(R.id.tv_last_message);
            tvTime = itemView.findViewById(R.id.tv_time);
            tvUnreadCount = itemView.findViewById(R.id.tv_unread_count);
        }
    }
}
