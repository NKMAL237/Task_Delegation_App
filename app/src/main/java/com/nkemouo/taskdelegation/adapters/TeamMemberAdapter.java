package com.nkemouo.taskdelegation.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.nkemouo.taskdelegation.R;
import com.nkemouo.taskdelegation.models.TeamMember;
import java.util.List;

public class TeamMemberAdapter extends RecyclerView.Adapter<TeamMemberAdapter.MemberViewHolder> {

    private Context context;
    private List<TeamMember> members;
    private OnMemberClickListener listener;

    public interface OnMemberClickListener {
        void onMemberClick(TeamMember member);
    }

    public TeamMemberAdapter(Context context, List<TeamMember> members, OnMemberClickListener listener) {
        this.context = context;
        this.members = members;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MemberViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_team_member, parent, false);
        return new MemberViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MemberViewHolder holder, int position) {
        TeamMember member = members.get(position);

        holder.tvAvatar.setText(member.getInitials());
        holder.tvName.setText(member.getName());
        holder.tvRole.setText(member.getRole());
        holder.tvTasksAssigned.setText(member.getTasksAssigned() + " assigned");
        holder.tvTasksDone.setText(member.getTasksCompleted() + " done");
        holder.tvCompletionRate.setText(member.getCompletionPercent() + "%");

        // Set avatar background color
        holder.cardAvatar.setCardBackgroundColor(
            ContextCompat.getColor(context, member.getAvatarColorRes()));

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onMemberClick(member);
        });
    }

    @Override
    public int getItemCount() { return members.size(); }

    public void updateMembers(List<TeamMember> newMembers) {
        this.members = newMembers;
        notifyDataSetChanged();
    }

    static class MemberViewHolder extends RecyclerView.ViewHolder {
        TextView tvAvatar, tvName, tvRole, tvTasksAssigned, tvTasksDone, tvCompletionRate;
        CardView cardAvatar;

        MemberViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAvatar = itemView.findViewById(R.id.tv_avatar);
            tvName = itemView.findViewById(R.id.tv_member_name);
            tvRole = itemView.findViewById(R.id.tv_member_role);
            tvTasksAssigned = itemView.findViewById(R.id.tv_tasks_assigned);
            tvTasksDone = itemView.findViewById(R.id.tv_tasks_done);
            tvCompletionRate = itemView.findViewById(R.id.tv_completion_rate);
            cardAvatar = itemView.getRootView().findViewById(R.id.tv_avatar)
                != null ? (CardView) itemView.findViewById(R.id.tv_avatar).getParent() : null;
        }
    }
}
