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
import com.yourapplication.models.Society;
import com.yourapplication.utils.ImageUtils;

import java.util.List;

public class SocietyAdapter extends RecyclerView.Adapter<SocietyAdapter.SocietyViewHolder> {

    private final List<Society> societyList;
    private final Context context;
    private final SocietyClickListener listener;

    public interface SocietyClickListener {
        void onSocietyClick(Society society, int position);
        void onSocietyLongClick(Society society, int position);
    }

    public SocietyAdapter(Context context, List<Society> societyList, SocietyClickListener listener) {
        this.context = context;
        this.societyList = societyList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SocietyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_society, parent, false);
        return new SocietyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SocietyViewHolder holder, int position) {
        Society society = societyList.get(position);

        holder.tvSocietyName.setText(society.getName());
        holder.tvSocietyDescription.setText(society.getDescription());

        String memberCountText = society.getMemberCount() + " " +
                (society.getMemberCount() == 1 ?
                        context.getString(R.string.member) :
                        context.getString(R.string.members));
        holder.tvMemberCount.setText(memberCountText);

        if (society.getImageUrl() != null && !society.getImageUrl().isEmpty()) {
            ImageUtils.loadImage(context, society.getImageUrl(), holder.ivSocietyImage);
        } else {
            holder.ivSocietyImage.setImageResource(R.drawable.ic_default_society);
        }

        if (society.isNew()) {
            holder.tvNewBadge.setVisibility(View.VISIBLE);
        } else {
            holder.tvNewBadge.setVisibility(View.GONE);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSocietyClick(society, holder.getAdapterPosition());
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (listener != null) {
                listener.onSocietyLongClick(society, holder.getAdapterPosition());
                return true;
            }
            return false;
        });
    }

    @Override
    public int getItemCount() {
        return societyList != null ? societyList.size() : 0;
    }

    public void updateSocieties(List<Society> newSocieties) {
        this.societyList.clear();
        this.societyList.addAll(newSocieties);
        notifyDataSetChanged();
    }

    public static class SocietyViewHolder extends RecyclerView.ViewHolder {
        ImageView ivSocietyImage;
        TextView tvSocietyName;
        TextView tvSocietyDescription;
        TextView tvMemberCount;
        TextView tvNewBadge;

        public SocietyViewHolder(@NonNull View itemView) {
            super(itemView);
            ivSocietyImage = itemView.findViewById(R.id.iv_society_image);
            tvSocietyName = itemView.findViewById(R.id.tv_society_name);
            tvSocietyDescription = itemView.findViewById(R.id.tv_society_description);
            tvMemberCount = itemView.findViewById(R.id.tv_member_count);
            tvNewBadge = itemView.findViewById(R.id.tv_new_badge);
        }
    }
}

