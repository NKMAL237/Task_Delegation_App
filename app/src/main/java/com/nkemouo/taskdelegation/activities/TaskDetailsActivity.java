package com.nkemouo.taskdelegation.activities;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.nkemouo.taskdelegation.R;
import com.nkemouo.taskdelegation.adapters.CommentAdapter;
import com.nkemouo.taskdelegation.models.Comment;
import java.util.ArrayList;
import java.util.List;

public class TaskDetailsActivity extends AppCompatActivity {

    private TextView tvTitleHeader, tvStatusBadge, tvPriorityBadge;
    private TextView tvAssignedTo, tvCreatedBy, tvDueDate, tvCreatedDate, tvDescription;
    private TextView tvProgressPercent;
    private ProgressBar progressBar;
    private CardView cardStatus, cardPriority;
    private MaterialButton btnStartTask, btnMarkDone;
    private RecyclerView rvComments;
    private TextInputEditText etComment;
    private MaterialButton btnSendComment;
    private CommentAdapter commentAdapter;
    private List<Comment> commentList = new ArrayList<>();

    private String currentStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_details);

        initViews();
        loadTaskData();
        setupComments();
        setupButtons();
    }

    private void initViews() {
        tvTitleHeader = findViewById(R.id.tv_task_title_header);
        tvStatusBadge = findViewById(R.id.tv_status_badge);
        tvPriorityBadge = findViewById(R.id.tv_priority_badge);
        tvAssignedTo = findViewById(R.id.tv_assigned_to);
        tvCreatedBy = findViewById(R.id.tv_created_by);
        tvDueDate = findViewById(R.id.tv_due_date);
        tvCreatedDate = findViewById(R.id.tv_created_date);
        tvDescription = findViewById(R.id.tv_description);
        tvProgressPercent = findViewById(R.id.tv_progress_percent);
        progressBar = findViewById(R.id.progress_bar);
        cardStatus = findViewById(R.id.card_status);
        cardPriority = findViewById(R.id.card_priority);
        btnStartTask = findViewById(R.id.btn_start_task);
        btnMarkDone = findViewById(R.id.btn_mark_done);
        rvComments = findViewById(R.id.rv_comments);
        etComment = findViewById(R.id.et_comment);
        btnSendComment = findViewById(R.id.btn_send_comment);

        ImageButton btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> finish());
    }

    private void loadTaskData() {
        String title = getIntent().getStringExtra("task_title");
        String status = getIntent().getStringExtra("task_status");
        String priority = getIntent().getStringExtra("task_priority");
        String assignee = getIntent().getStringExtra("task_assignee");
        String description = getIntent().getStringExtra("task_description");
        String dueDate = getIntent().getStringExtra("task_due_date");
        String createdDate = getIntent().getStringExtra("task_created_date");

        currentStatus = status != null ? status : "TODO";

        if (title != null) tvTitleHeader.setText(title);
        if (assignee != null) tvAssignedTo.setText(assignee);
        tvCreatedBy.setText("Lucien N.");
        if (dueDate != null) tvDueDate.setText(dueDate);
        if (createdDate != null) tvCreatedDate.setText(createdDate);
        if (description != null) tvDescription.setText(description);

        // Status
        updateStatusUI(currentStatus);

        // Priority badge
        if ("HIGH".equals(priority)) {
            tvPriorityBadge.setText("🔴 High");
            cardPriority.setCardBackgroundColor(ContextCompat.getColor(this, R.color.priority_high));
        } else if ("MEDIUM".equals(priority)) {
            tvPriorityBadge.setText("🟡 Medium");
            cardPriority.setCardBackgroundColor(ContextCompat.getColor(this, R.color.priority_medium));
        } else {
            tvPriorityBadge.setText("🟢 Low");
            cardPriority.setCardBackgroundColor(ContextCompat.getColor(this, R.color.priority_low));
        }

        // Progress
        int progress = "IN_PROGRESS".equals(currentStatus) ? 60 : "DONE".equals(currentStatus) ? 100 : 0;
        progressBar.setProgress(progress);
        tvProgressPercent.setText(progress + "%");
    }

    private void updateStatusUI(String status) {
        String label;
        int color;
        switch (status) {
            case "IN_PROGRESS": label = "In Progress"; color = R.color.status_inprogress; break;
            case "DONE": label = "Done"; color = R.color.status_done; break;
            case "OVERDUE": label = "Overdue"; color = R.color.status_overdue; break;
            default: label = "To Do"; color = R.color.status_todo; break;
        }
        tvStatusBadge.setText(label);
        cardStatus.setCardBackgroundColor(ContextCompat.getColor(this, color));
    }

    private void setupComments() {
        // Sample comments
        commentList.add(new Comment("1", "Alice Martin",
            "I'm working on the wireframes, should be done by EOD.", "1h ago", R.color.avatar_1));
        commentList.add(new Comment("2", "Lucien N.",
            "Great! Please share the Figma link once ready.", "30m ago", R.color.avatar_2));

        commentAdapter = new CommentAdapter(this, commentList);
        rvComments.setLayoutManager(new LinearLayoutManager(this));
        rvComments.setAdapter(commentAdapter);
    }

    private void setupButtons() {
        btnStartTask.setOnClickListener(v -> {
            if (!"DONE".equals(currentStatus)) {
                currentStatus = "IN_PROGRESS";
                updateStatusUI(currentStatus);
                progressBar.setProgress(30);
                tvProgressPercent.setText("30%");
                Toast.makeText(this, "Task started!", Toast.LENGTH_SHORT).show();
            }
        });

        btnMarkDone.setOnClickListener(v -> {
            currentStatus = "DONE";
            updateStatusUI(currentStatus);
            progressBar.setProgress(100);
            tvProgressPercent.setText("100%");
            Toast.makeText(this, "🎉 Task marked as done!", Toast.LENGTH_SHORT).show();
        });

        btnSendComment.setOnClickListener(v -> {
            String text = etComment.getText() != null ? etComment.getText().toString().trim() : "";
            if (!text.isEmpty()) {
                Comment newComment = new Comment(
                    String.valueOf(commentList.size() + 1),
                    "Lucien N.", text, "Just now", R.color.avatar_3);
                commentAdapter.addComment(newComment);
                commentList.add(newComment);
                etComment.setText("");
                rvComments.scrollToPosition(0);
            } else {
                Toast.makeText(this, "Enter a comment first", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
