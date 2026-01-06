package com.example.campusnavigator.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campusnavigator.R;
import com.example.campusnavigator.models.Department;

import java.util.ArrayList;

public class DepartmentAdapter extends RecyclerView.Adapter<DepartmentAdapter.DepartmentViewHolder> {

    private ArrayList<Department> list;

    public DepartmentAdapter(ArrayList<Department> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public DepartmentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_department, parent, false);
        return new DepartmentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DepartmentViewHolder holder, int position) {
        Department dept = list.get(position);

        holder.txtName.setText(dept.getName());
        holder.txtFaculty.setText(dept.getFaculty());
        holder.txtDesc.setText(dept.getDescription());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class DepartmentViewHolder extends RecyclerView.ViewHolder {

        TextView txtName, txtFaculty, txtDesc;

        public DepartmentViewHolder(@NonNull View itemView) {
            super(itemView);

            txtName = itemView.findViewById(R.id.txtDeptName);
            txtFaculty = itemView.findViewById(R.id.txtDeptFaculty);
            txtDesc = itemView.findViewById(R.id.txtDeptDesc);
        }
    }
}
