package com.nkemouo.taskdelegation.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.nkemouo.taskdelegation.R;
import com.nkemouo.taskdelegation.adapters.TaskAdapter;
import com.nkemouo.taskdelegation.adapters.TeamMemberAdapter;
import com.nkemouo.taskdelegation.models.Task;
import com.nkemouo.taskdelegation.models.TeamMember;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DashboardFragment extends Fragment {

    private RecyclerView rvRecentTasks, rvTeamOverview;
    private TaskAdapter taskAdapter;
    private TeamMemberAdapter memberAdapter;
    private TextView tvDate, tvTotalTasks, tvDoneTasks, tvInProgressTasks, tvOverdueTasks;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_dashboard, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Init views
        tvDate = view.findViewById(R.id.tv_date);
        tvTotalTasks = view.findViewById(R.id.tv_total_tasks);
        tvDoneTasks = view.findViewById(R.id.tv_done_tasks);
        tvInProgressTasks = view.findViewById(R.id.tv_inprogress_tasks);
        tvOverdueTasks = view.findViewById(R.id.tv_overdue_tasks);
        rvRecentTasks = view.findViewById(R.id.rv_recent_tasks);
        rvTeamOverview = view.findViewById(R.id.rv_team_overview);

        FloatingActionButton fab = view.findViewById(R.id.fab_new_task);
        TextView tvViewAll = view.findViewById(R.id.tv_view_all);
        TextView tvViewTeam = view.findViewById(R.id.tv_view_team);

        // Set date
        SimpleDateFormat sdf = new SimpleDateFormat("EEEE, MMM yyyy", Locale.getDefault());
        tvDate.setText(sdf.format(new Date()));

        // Stats
        tvTotalTasks.setText("12");
        tvDoneTasks.setText("5");
        tvInProgressTasks.setText("4");
        tvOverdueTasks.setText("3");

        // Tasks RecyclerView
        List<Task> tasks = getSampleTasks();
        taskAdapter = new TaskAdapter(requireContext(), tasks, task -> {
            Intent intent = new Intent(requireContext(), TaskDetailsActivity.class);
            intent.putExtra("task_id", task.getId());
            intent.putExtra("task_title", task.getTitle());
            intent.putExtra("task_status", task.getStatus());
            intent.putExtra("task_priority", task.getPriority());
            intent.putExtra("task_assignee", task.getAssignedToName());
            intent.putExtra("task_description", task.getDescription());
            intent.putExtra("task_due_date", task.getDueDate());
            intent.putExtra("task_created_date", task.getCreatedDate());
            startActivity(intent);
        });
        rvRecentTasks.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvRecentTasks.setAdapter(taskAdapter);

        // Team RecyclerView
        List<TeamMember> members = getSampleMembers();
        memberAdapter = new TeamMemberAdapter(requireContext(), members, member -> {
            // Open team members
            startActivity(new Intent(requireContext(), TeamMembersActivity.class));
        });
        rvTeamOverview.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvTeamOverview.setAdapter(memberAdapter);

        // FAB
        fab.setOnClickListener(v ->
            startActivity(new Intent(requireContext(), TaskAssignmentActivity.class)));

        tvViewAll.setOnClickListener(v ->
            startActivity(new Intent(requireContext(), TaskAssignmentActivity.class)));

        tvViewTeam.setOnClickListener(v ->
            startActivity(new Intent(requireContext(), TeamMembersActivity.class)));
    }

    private List<Task> getSampleTasks() {
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task("1", "Design Login Screen", "Create full login UI design",
            "Alice Martin", "Lucien N.", "HIGH", "IN_PROGRESS", "Jan 30", "Jan 10"));
        tasks.add(new Task("2", "Set Up API Endpoints", "REST API for user auth",
            "Bob Smith", "Lucien N.", "HIGH", "TODO", "Feb 05", "Jan 12"));
        tasks.add(new Task("3", "Write Unit Tests", "Cover all service methods",
            "Carol White", "Lucien N.", "MEDIUM", "IN_PROGRESS", "Jan 25", "Jan 08"));
        tasks.add(new Task("4", "Database Schema", "Design relational schema",
            "David Brown", "Lucien N.", "HIGH", "DONE", "Jan 20", "Jan 05"));
        tasks.add(new Task("5", "Deploy to Staging", "CI/CD pipeline setup",
            "Eva Green", "Lucien N.", "MEDIUM", "OVERDUE", "Jan 15", "Jan 01"));
        return tasks;
    }

    private List<TeamMember> getSampleMembers() {
        List<TeamMember> members = new ArrayList<>();
        members.add(new TeamMember("1", "Alice Martin", "UI Designer", "alice@team.com",
            4, 3, R.color.avatar_1));
        members.add(new TeamMember("2", "Bob Smith", "Backend Dev", "bob@team.com",
            3, 1, R.color.avatar_2));
        members.add(new TeamMember("3", "Carol White", "QA Engineer", "carol@team.com",
            3, 2, R.color.avatar_3));
        return members;
    }
}
