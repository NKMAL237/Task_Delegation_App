package com.nkemouo.taskdelegation.activities;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.nkemouo.taskdelegation.R;
import com.nkemouo.taskdelegation.adapters.ActivityLogAdapter;
import com.nkemouo.taskdelegation.models.ActivityLog;
import java.util.ArrayList;
import java.util.List;

public class ActivityLogsActivity extends AppCompatActivity {

    private RecyclerView rvLogs;
    private ActivityLogAdapter adapter;
    private List<ActivityLog> allLogs;
    private ChipGroup chipGroupFilter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_logs);

        rvLogs = findViewById(R.id.rv_activity_logs);
        chipGroupFilter = findViewById(R.id.chip_group_filter);

        allLogs = getSampleLogs();
        adapter = new ActivityLogAdapter(this, new ArrayList<>(allLogs));
        rvLogs.setLayoutManager(new LinearLayoutManager(this));
        rvLogs.setAdapter(adapter);

        // Filter chips
        chipGroupFilter.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.chip_all || checkedId == -1) {
                adapter.updateLogs(new ArrayList<>(allLogs));
            } else if (checkedId == R.id.chip_filter_tasks) {
                filterLogs("Task");
            } else if (checkedId == R.id.chip_filter_members) {
                filterLogs("Member");
            } else if (checkedId == R.id.chip_filter_comments) {
                filterLogs("Comment");
            }
        });

        // Select "All" by default
        Chip chipAll = findViewById(R.id.chip_all);
        chipAll.setChecked(true);
    }

    private void filterLogs(String type) {
        List<ActivityLog> filtered = new ArrayList<>();
        for (ActivityLog log : allLogs) {
            if (log.getType().equals(type)) {
                filtered.add(log);
            }
        }
        adapter.updateLogs(filtered);
    }

    private List<ActivityLog> getSampleLogs() {
        List<ActivityLog> logs = new ArrayList<>();
        logs.add(new ActivityLog("1", "Lucien N.",
            "assigned 'Design Login Screen' to Alice Martin",
            "Task", "2h ago", R.color.avatar_2));
        logs.add(new ActivityLog("2", "Alice Martin",
            "updated status of 'Design Login Screen' to In Progress",
            "Task", "1h 45m ago", R.color.avatar_1));
        logs.add(new ActivityLog("3", "Bob Smith",
            "created task 'Set Up API Endpoints'",
            "Task", "1h 30m ago", R.color.avatar_3));
        logs.add(new ActivityLog("4", "Lucien N.",
            "added Eva Green to the team",
            "Member", "1h ago", R.color.avatar_2));
        logs.add(new ActivityLog("5", "Carol White",
            "commented on 'Write Unit Tests': Let me check the coverage",
            "Comment", "45m ago", R.color.avatar_4));
        logs.add(new ActivityLog("6", "David Brown",
            "marked 'Database Schema' as Done",
            "Task", "30m ago", R.color.avatar_5));
        logs.add(new ActivityLog("7", "Eva Green",
            "joined the project team",
            "Member", "20m ago", R.color.avatar_1));
        logs.add(new ActivityLog("8", "Lucien N.",
            "commented on 'Deploy to Staging': This is overdue, needs attention!",
            "Comment", "10m ago", R.color.avatar_2));
        logs.add(new ActivityLog("9", "Alice Martin",
            "uploaded attachment to 'Design Login Screen'",
            "Task", "5m ago", R.color.avatar_1));
        logs.add(new ActivityLog("10", "Bob Smith",
            "updated priority of 'Set Up API Endpoints' to High",
            "Task", "2m ago", R.color.avatar_3));
        return logs;
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
