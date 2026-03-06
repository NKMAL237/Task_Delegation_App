package com.nkemouo.taskdelegation.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.nkemouo.taskdelegation.R;
import com.nkemouo.taskdelegation.models.ActivityLog;
import java.util.List;

public class ActivityLogAdapter extends RecyclerView.Adapter<ActivityLogAdapter.LogViewHolder> {

    private Context context;
    private List<ActivityLog> logs;

    public ActivityLogAdapter(Context context, List<ActivityLog> logs) {
        this.context = context;
        this.logs = logs;
    }

    @NonNull
    @Override
    public LogViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_activity_log, parent, false);
        return new LogViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LogViewHolder holder, int position) {
        ActivityLog log = logs.get(position);

        holder.tvAvatar.setText(log.getActorInitials());
        holder.tvActor.setText(log.getActorName());
        holder.tvAction.setText(log.getAction());
        holder.tvTime.setText(log.getTimeAgo());
        holder.tvType.setText(log.getType());

        // Avatar color
        if (holder.tvAvatar.getParent() instanceof CardView) {
            ((CardView) holder.tvAvatar.getParent()).setCardBackgroundColor(
                ContextCompat.getColor(context, log.getAvatarColorRes()));
        }

        // Type badge color
        int typeBadgeColor;
        switch (log.getType()) {
            case "Member": typeBadgeColor = R.color.status_done; break;
            case "Comment": typeBadgeColor = R.color.priority_medium; break;
            default: typeBadgeColor = R.color.primary_light; break;
        }
        holder.cardType.setCardBackgroundColor(ContextCompat.getColor(context, typeBadgeColor));
    }

    @Override
    public int getItemCount() { return logs.size(); }

    public void updateLogs(List<ActivityLog> newLogs) {
        this.logs = newLogs;
        notifyDataSetChanged();
    }

    static class LogViewHolder extends RecyclerView.ViewHolder {
        TextView tvAvatar, tvActor, tvAction, tvTime, tvType;
        CardView cardType;

        LogViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAvatar = itemView.findViewById(R.id.tv_log_avatar);
            tvActor = itemView.findViewById(R.id.tv_log_actor);
            tvAction = itemView.findViewById(R.id.tv_log_action);
            tvTime = itemView.findViewById(R.id.tv_log_time);
            tvType = itemView.findViewById(R.id.tv_log_type);
            cardType = itemView.findViewById(R.id.card_log_type);
        }
    }
}
