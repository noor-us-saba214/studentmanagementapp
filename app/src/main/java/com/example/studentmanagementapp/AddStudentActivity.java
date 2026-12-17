package com.example.studentmanagementapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class AddStudentActivity extends AppCompatActivity {

    private EditText etName, etRoll, etDept, etEmail;
    private Button btnSave;
    private DatabaseReference studentsRef;
    private String editingStudentId = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_student);

        studentsRef = FirebaseDatabase.getInstance().getReference("students");

        etName = findViewById(R.id.etName);
        etRoll = findViewById(R.id.etRoll);
        etDept = findViewById(R.id.etDept);
        etEmail = findViewById(R.id.etEmail);
        btnSave = findViewById(R.id.btnSaveStudent);

        if (getIntent() != null && getIntent().hasExtra("student_id")) {
            editingStudentId = getIntent().getStringExtra("student_id");
            etName.setText(getIntent().getStringExtra("name"));
            etRoll.setText(getIntent().getStringExtra("roll"));
            etDept.setText(getIntent().getStringExtra("dept"));
            etEmail.setText(getIntent().getStringExtra("email"));
            btnSave.setText("Update Student");
        }

        btnSave.setOnClickListener(v -> saveStudent());
    }

    private void saveStudent() {
        String name = etName.getText().toString().trim();
        String roll = etRoll.getText().toString().trim();
        String dept = etDept.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        if (TextUtils.isEmpty(name)) {
            etName.setError("Name required");
            return;
        }
        if (TextUtils.isEmpty(roll)) {
            etRoll.setError("Roll number required");
            return;
        }
        if (TextUtils.isEmpty(dept)) {
            etDept.setError("Department required");
            return;
        }

        String id = (editingStudentId != null) ? editingStudentId : studentsRef.push().getKey();
        if (id == null) {
            Toast.makeText(this, "Could not generate ID", Toast.LENGTH_SHORT).show();
            return;
        }

        Student student = new Student(id, name, roll, dept, email);
        btnSave.setEnabled(false);

        studentsRef.child(id).setValue(student)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(this, editingStudentId != null ? "Student updated!" : "Student added!", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e -> {
                    btnSave.setEnabled(true);
                    Toast.makeText(this, "Save failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
    }
}