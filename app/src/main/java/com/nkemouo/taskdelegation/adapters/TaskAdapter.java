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
import com.nkemouo.taskdelegation.models.Task;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private Context context;
    private List<Task> tasks;
    private OnTaskClickListener listener;

    public interface OnTaskClickListener {
        void onTaskClick(Task task);
    }

    public TaskAdapter(Context context, List<Task> tasks, OnTaskClickListener listener) {
        this.context = context;
        this.tasks = tasks;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = tasks.get(position);

        holder.tvTitle.setText(task.getTitle());
        holder.tvAssigneeName.setText(task.getAssignedToName());
        holder.tvAssigneeAvatar.setText(task.getAssigneeInitials());
        holder.tvDueDate.setText(task.getDueDate());
        holder.tvStatus.setText(getStatusLabel(task.getStatus()));

        // Status badge color
        holder.cardStatusBadge.setCardBackgroundColor(
            ContextCompat.getColor(context, getStatusColor(task.getStatus())));

        // Priority indicator color
        holder.viewPriorityIndicator.setBackgroundColor(
            ContextCompat.getColor(context, getPriorityColor(task.getPriority())));

        // Avatar background color
        holder.tvAssigneeAvatar.getBackground();

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onTaskClick(task);
        });
    }

    private String getStatusLabel(String status) {
        switch (status) {
            case "TODO": return "To Do";
            case "IN_PROGRESS": return "Active";
            case "DONE": return "Done";
            case "OVERDUE": return "Overdue";
            default: return status;
        }
    }

    private int getStatusColor(String status) {
        switch (status) {
            case "IN_PROGRESS": return R.color.status_inprogress;
            case "DONE": return R.color.status_done;
            case "OVERDUE": return R.color.status_overdue;
            default: return R.color.status_todo;
        }
    }

    private int getPriorityColor(String priority) {
        switch (priority) {
            case "HIGH": return R.color.priority_high;
            case "MEDIUM": return R.color.priority_medium;
            case "LOW": return R.color.priority_low;
            default: return R.color.priority_medium;
        }
    }

    @Override
    public int getItemCount() { return tasks.size(); }

    public void updateTasks(List<Task> newTasks) {
        this.tasks = newTasks;
        notifyDataSetChanged();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvAssigneeName, tvAssigneeAvatar, tvDueDate, tvStatus;
        CardView cardStatusBadge;
        View viewPriorityIndicator;

        TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_task_title);
            tvAssigneeName = itemView.findViewById(R.id.tv_assignee_name);
            tvAssigneeAvatar = itemView.findViewById(R.id.tv_assignee_avatar);
            tvDueDate = itemView.findViewById(R.id.tv_due_date);
            tvStatus = itemView.findViewById(R.id.tv_task_status);
            cardStatusBadge = itemView.findViewById(R.id.card_status_badge);
            viewPriorityIndicator = itemView.findViewById(R.id.view_priority_indicator);
        }
    }
}
