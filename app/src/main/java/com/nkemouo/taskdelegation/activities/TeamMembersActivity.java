package com.nkemouo.taskdelegation.activities;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;
import com.nkemouo.taskdelegation.R;
import com.nkemouo.taskdelegation.adapters.TeamMemberAdapter;
import com.nkemouo.taskdelegation.models.TeamMember;
import java.util.ArrayList;
import java.util.List;

public class TeamMembersActivity extends AppCompatActivity {

    private RecyclerView rvMembers;
    private TeamMemberAdapter adapter;
    private List<TeamMember> allMembers;
    private TextInputEditText etSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_team_members);

        rvMembers = findViewById(R.id.rv_team_members);
        etSearch = findViewById(R.id.et_search_member);
        FloatingActionButton fab = findViewById(R.id.fab_add_member);

        allMembers = getSampleMembers();
        adapter = new TeamMemberAdapter(this, new ArrayList<>(allMembers),
            member -> Toast.makeText(this, member.getName() + " - " + member.getRole(),
                Toast.LENGTH_SHORT).show());

        rvMembers.setLayoutManager(new LinearLayoutManager(this));
        rvMembers.setAdapter(adapter);

        // Search functionality
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int st, int c, int a) {}
            @Override public void afterTextChanged(Editable s) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().toLowerCase().trim();
                List<TeamMember> filtered = new ArrayList<>();
                for (TeamMember m : allMembers) {
                    if (m.getName().toLowerCase().contains(query)
                        || m.getRole().toLowerCase().contains(query)) {
                        filtered.add(m);
                    }
                }
                adapter.updateMembers(filtered);
            }
        });

        // FAB - Add member dialog
        fab.setOnClickListener(v -> showAddMemberDialog());
        findViewById(R.id.btn_add_member).setOnClickListener(v -> showAddMemberDialog());
    }

    private void showAddMemberDialog() {
        // Simple Toast for now — in production you'd show a Dialog or new Activity
        Toast.makeText(this, "Add Member dialog would open here", Toast.LENGTH_SHORT).show();
    }

    private List<TeamMember> getSampleMembers() {
        List<TeamMember> list = new ArrayList<>();
        list.add(new TeamMember("1", "Alice Martin", "UI Designer",
            "alice@team.com", 4, 3, R.color.avatar_1));
        list.add(new TeamMember("2", "Bob Smith", "Backend Developer",
            "bob@team.com", 3, 1, R.color.avatar_2));
        list.add(new TeamMember("3", "Carol White", "QA Engineer",
            "carol@team.com", 3, 2, R.color.avatar_3));
        list.add(new TeamMember("4", "David Brown", "DevOps Engineer",
            "david@team.com", 2, 2, R.color.avatar_4));
        list.add(new TeamMember("5", "Eva Green", "Frontend Developer",
            "eva@team.com", 2, 0, R.color.avatar_5));
        return list;
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
