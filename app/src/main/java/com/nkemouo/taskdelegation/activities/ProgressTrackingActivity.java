package com.nkemouo.taskdelegation.activities;

import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.nkemouo.taskdelegation.R;
import com.nkemouo.taskdelegation.models.TeamMember;
import java.util.ArrayList;
import java.util.List;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;

public class ProgressTrackingActivity extends AppCompatActivity {

    private TextView tvOverallPercent, tvStatTodo, tvStatInProgress, tvStatOverdue;
    private ProgressBar progressOverall;
    private RecyclerView rvMemberProgress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress_tracking);

        initViews();
        loadData();
    }

    private void initViews() {
        tvOverallPercent = findViewById(R.id.tv_overall_percent);
        tvStatTodo = findViewById(R.id.tv_stat_todo);
        tvStatInProgress = findViewById(R.id.tv_stat_inprogress);
        tvStatOverdue = findViewById(R.id.tv_stat_overdue);
        progressOverall = findViewById(R.id.progress_overall);
        rvMemberProgress = findViewById(R.id.rv_member_progress);
    }

    private void loadData() {
        // Overall stats
        tvOverallPercent.setText("58%");
        progressOverall.setProgress(58);
        tvStatTodo.setText("2");
        tvStatInProgress.setText("3");
        tvStatOverdue.setText("2");

        // Member progress adapter (inline for simplicity)
        List<TeamMember> members = new ArrayList<>();
        members.add(new TeamMember("1", "Alice Martin", "UI Designer", "", 4, 3, R.color.avatar_1));
        members.add(new TeamMember("2", "Bob Smith", "Backend Dev", "", 3, 1, R.color.avatar_2));
        members.add(new TeamMember("3", "Carol White", "QA Engineer", "", 3, 2, R.color.avatar_3));
        members.add(new TeamMember("4", "David Brown", "DevOps", "", 2, 2, R.color.avatar_4));
        members.add(new TeamMember("5", "Eva Green", "Frontend Dev", "", 2, 0, R.color.avatar_5));

        MemberProgressAdapter adapter = new MemberProgressAdapter(this, members);
        rvMemberProgress.setLayoutManager(new LinearLayoutManager(this));
        rvMemberProgress.setAdapter(adapter);
    }

    // Inner Adapter for member progress
    static class MemberProgressAdapter extends RecyclerView.Adapter<MemberProgressAdapter.VH> {
        private Context ctx;
        private List<TeamMember> members;

        MemberProgressAdapter(Context ctx, List<TeamMember> members) {
            this.ctx = ctx;
            this.members = members;
        }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(ctx).inflate(R.layout.item_member_progress, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH h, int pos) {
            TeamMember m = members.get(pos);
            h.tvAvatar.setText(m.getInitials());
            h.tvName.setText(m.getName());
            h.tvPercent.setText(m.getCompletionPercent() + "%");
            h.tvStats.setText(m.getTasksCompleted() + "/" + m.getTasksAssigned() + " tasks");
            h.pbMember.setProgress(m.getCompletionPercent());

            if (h.tvAvatar.getParent() instanceof CardView) {
                ((CardView) h.tvAvatar.getParent()).setCardBackgroundColor(
                    ContextCompat.getColor(ctx, m.getAvatarColorRes()));
            }
        }

        @Override
        public int getItemCount() { return members.size(); }

        static class VH extends RecyclerView.ViewHolder {
            TextView tvAvatar, tvName, tvPercent, tvStats;
            ProgressBar pbMember;

            VH(@NonNull View v) {
                super(v);
                tvAvatar = v.findViewById(R.id.tv_mp_avatar);
                tvName = v.findViewById(R.id.tv_mp_name);
                tvPercent = v.findViewById(R.id.tv_mp_percent);
                tvStats = v.findViewById(R.id.tv_mp_stats);
                pbMember = v.findViewById(R.id.pb_member);
            }
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
