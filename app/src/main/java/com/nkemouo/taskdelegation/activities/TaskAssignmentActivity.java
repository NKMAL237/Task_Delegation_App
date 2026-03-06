package com.nkemouo.taskdelegation.activities;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.nkemouo.taskdelegation.R;
import java.util.Calendar;

public class TaskAssignmentActivity extends AppCompatActivity {

    private TextInputEditText etTitle, etDescription, etDueDate, etTags;
    private AutoCompleteTextView acvAssignTo;
    private ChipGroup chipGroupPriority;
    private MaterialButton btnSubmit, btnSaveDraft;
    private TextInputLayout tilDueDate;

    private final String[] teamMembers = {
        "Alice Martin", "Bob Smith", "Carol White", "David Brown", "Eva Green"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_assignment);

        initViews();
        setupAssigneeDropdown();
        setupDatePicker();
        setupButtons();
    }

    private void initViews() {
        etTitle = findViewById(R.id.et_task_title);
        etDescription = findViewById(R.id.et_description);
        etDueDate = findViewById(R.id.et_due_date);
        etTags = findViewById(R.id.et_tags);
        acvAssignTo = findViewById(R.id.acv_assign_to);
        chipGroupPriority = findViewById(R.id.chip_group_priority);
        btnSubmit = findViewById(R.id.btn_submit_task);
        btnSaveDraft = findViewById(R.id.btn_save_draft);
        tilDueDate = findViewById(R.id.til_due_date);
    }

    private void setupAssigneeDropdown() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
            this, android.R.layout.simple_dropdown_item_1line, teamMembers);
        acvAssignTo.setAdapter(adapter);
    }

    private void setupDatePicker() {
        etDueDate.setOnClickListener(v -> showDatePicker());
        tilDueDate.setEndIconOnClickListener(v -> showDatePicker());
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        new DatePickerDialog(this,
            (view, year, month, dayOfMonth) -> {
                String date = String.format("%d/%02d/%02d", year, month + 1, dayOfMonth);
                etDueDate.setText(date);
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show();
    }

    private void setupButtons() {
        btnSubmit.setOnClickListener(v -> submitTask());
        btnSaveDraft.setOnClickListener(v -> {
            Toast.makeText(this, "Task saved as draft", Toast.LENGTH_SHORT).show();
        });
    }

    private void submitTask() {
        String title = etTitle.getText() != null ? etTitle.getText().toString().trim() : "";
        String assignee = acvAssignTo.getText().toString().trim();
        String dueDate = etDueDate.getText() != null ? etDueDate.getText().toString().trim() : "";

        // Validation
        boolean valid = true;
        if (title.isEmpty()) {
            findViewById(R.id.til_task_title).requestFocus();
            Toast.makeText(this, "Please enter a task title", Toast.LENGTH_SHORT).show();
            valid = false;
        } else if (assignee.isEmpty()) {
            Toast.makeText(this, "Please select an assignee", Toast.LENGTH_SHORT).show();
            valid = false;
        } else if (dueDate.isEmpty()) {
            Toast.makeText(this, "Please select a due date", Toast.LENGTH_SHORT).show();
            valid = false;
        } else if (chipGroupPriority.getCheckedChipId() == -1) {
            Toast.makeText(this, "Please select a priority", Toast.LENGTH_SHORT).show();
            valid = false;
        }

        if (valid) {
            Toast.makeText(this, "✅ Task assigned to " + assignee + "!", Toast.LENGTH_LONG).show();
            finish();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
