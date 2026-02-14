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
import com.yourapplication.models.DailyDrop;
import com.yourapplication.utils.ImageUtils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DailyDropAdapter extends RecyclerView.Adapter<DailyDropAdapter.DailyDropViewHolder> {

    private final List<DailyDrop> dailyDropList;
    private final Context context;
    private final DailyDropClickListener listener;
    private final SimpleDateFormat dateFormat;

    public interface DailyDropClickListener {
        void onDailyDropClick(DailyDrop dailyDrop, int position);
        void onDailyDropLongClick(DailyDrop dailyDrop, int position);
        void onLikeClick(DailyDrop dailyDrop, int position);
        void onCommentClick(DailyDrop dailyDrop, int position);
        void onShareClick(DailyDrop dailyDrop, int position);
    }

    public DailyDropAdapter(Context context, List<DailyDrop> dailyDropList, DailyDropClickListener listener) {
        this.context = context;
        this.dailyDropList = dailyDropList;
        this.listener = listener;
        this.dateFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
    }

    @NonNull
    @Override
    public DailyDropViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_daily_drop, parent, false);
        return new DailyDropViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DailyDropViewHolder holder, int position) {
        DailyDrop dailyDrop = dailyDropList.get(position);

        // Set author info
        holder.tvAuthorName.setText(dailyDrop.getAuthorName());

        // Format and set date
        if (dailyDrop.getTimestamp() > 0) {
            String formattedDate = dateFormat.format(new Date(dailyDrop.getTimestamp()));
            holder.tvDate.setText(formattedDate);
        } else {
            holder.tvDate.setText(R.string.just_now);
        }

        // Set title and content
        holder.tvTitle.setText(dailyDrop.getTitle());
        holder.tvContent.setText(dailyDrop.getContent());

        // Set counters
        holder.tvLikeCount.setText(String.valueOf(dailyDrop.getLikeCount()));
        holder.tvCommentCount.setText(String.valueOf(dailyDrop.getCommentCount()));

        // Set like status
        if (dailyDrop.isLiked()) {
            holder.ivLike.setImageResource(R.drawable.ic_like_filled);
        } else {
            holder.ivLike.setImageResource(R.drawable.ic_like_outline);
        }

        // Load author profile image
        if (dailyDrop.getAuthorImageUrl() != null && !dailyDrop.getAuthorImageUrl().isEmpty()) {
            ImageUtils.loadCircularImage(context, dailyDrop.getAuthorImageUrl(), holder.ivAuthorImage);
        } else {
            holder.ivAuthorImage.setImageResource(R.drawable.ic_default_profile);
        }

        // Load content image if available
        if (dailyDrop.getImageUrl() != null && !dailyDrop.getImageUrl().isEmpty()) {
            holder.ivContentImage.setVisibility(View.VISIBLE);
            ImageUtils.loadImage(context, dailyDrop.getImageUrl(), holder.ivContentImage);
        } else {
            holder.ivContentImage.setVisibility(View.GONE);
        }

        // Set click listeners
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDailyDropClick(dailyDrop, holder.getAdapterPosition());
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (listener != null) {
                listener.onDailyDropLongClick(dailyDrop, holder.getAdapterPosition());
                return true;
            }
            return false;
        });

        holder.ivLike.setOnClickListener(v -> {
            if (listener != null) {
                listener.onLikeClick(dailyDrop, holder.getAdapterPosition());
            }
        });

        holder.ivComment.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCommentClick(dailyDrop, holder.getAdapterPosition());
            }
        });

        holder.ivShare.setOnClickListener(v -> {
            if (listener != null) {
                listener.onShareClick(dailyDrop, holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return dailyDropList != null ? dailyDropList.size() : 0;
    }

    public void updateDailyDrops(List<DailyDrop> newDailyDrops) {
        this.dailyDropList.clear();
        this.dailyDropList.addAll(newDailyDrops);
        notifyDataSetChanged();
    }

    public static class DailyDropViewHolder extends RecyclerView.ViewHolder {
        ImageView ivAuthorImage;
        TextView tvAuthorName;
        TextView tvDate;
        TextView tvTitle;
        TextView tvContent;
        ImageView ivContentImage;
        ImageView ivLike;
        TextView tvLikeCount;
        ImageView ivComment;
        TextView tvCommentCount;
        ImageView ivShare;

        public DailyDropViewHolder(@NonNull View itemView) {
            super(itemView);
            ivAuthorImage = itemView.findViewById(R.id.iv_author_image);
            tvAuthorName = itemView.findViewById(R.id.tv_author_name);
            tvDate = itemView.findViewById(R.id.tv_date);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvContent = itemView.findViewById(R.id.tv_content);
            ivContentImage = itemView.findViewById(R.id.iv_content_image);
            ivLike = itemView.findViewById(R.id.iv_like);
            tvLikeCount = itemView.findViewById(R.id.tv_like_count);
            ivComment = itemView.findViewById(R.id.iv_comment);
            tvCommentCount = itemView.findViewById(R.id.tv_comment_count);
            ivShare = itemView.findViewById(R.id.iv_share);
        }
    }
}
