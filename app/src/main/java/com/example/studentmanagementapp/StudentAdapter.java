package com.example.studentmanagementapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    public interface OnStudentActionListener {
        void onEdit(Student student);
        void onDelete(Student student);
    }

    private final List<Student> studentList;
    private final List<Student> fullList;
    private final OnStudentActionListener listener;

    public StudentAdapter(List<Student> studentList, OnStudentActionListener listener) {
        this.studentList = studentList;
        this.fullList = new ArrayList<>(studentList);
        this.listener = listener;
    }

    public void updateData(List<Student> newStudents) {
        studentList.clear();
        studentList.addAll(newStudents);
        fullList.clear();
        fullList.addAll(newStudents);
        notifyDataSetChanged();
    }

    public void filter(String query) {
        studentList.clear();
        if (query == null || query.trim().isEmpty()) {
            studentList.addAll(fullList);
        } else {
            String lower = query.toLowerCase().trim();
            for (Student s : fullList) {
                if ((s.getName() != null && s.getName().toLowerCase().contains(lower)) ||
                        (s.getRollNumber() != null && s.getRollNumber().toLowerCase().contains(lower)) ||
                        (s.getDepartment() != null && s.getDepartment().toLowerCase().contains(lower))) {
                    studentList.add(s);
                }
            }
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_student, parent, false);
        return new StudentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        Student student = studentList.get(position);
        holder.tvName.setText(student.getName());
        holder.tvRollDept.setText("Roll: " + student.getRollNumber() + " • " + student.getDepartment());
        holder.tvEmail.setText(student.getEmail());

        holder.btnEdit.setOnClickListener(v -> listener.onEdit(student));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(student));
    }

    @Override
    public int getItemCount() {
        return studentList.size();
    }

    static class StudentViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvRollDept, tvEmail;
        ImageButton btnEdit, btnDelete;

        StudentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvStudentName);
            tvRollDept = itemView.findViewById(R.id.tvStudentRollDept);
            tvEmail = itemView.findViewById(R.id.tvStudentEmail);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}