package com.example.campusnavigator.ui;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.campusnavigator.R;
import com.example.campusnavigator.models.Department;
import com.example.campusnavigator.utils.XmlDepartmentParser;

import java.util.ArrayList;

public class DepartmentsFragment extends Fragment {

    public DepartmentsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_departments, container, false);

        // Initialize RecyclerView
        RecyclerView recyclerView = view.findViewById(R.id.rvDepartments);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Load data from XML
        ArrayList<Department> list = XmlDepartmentParser.loadDepartments(getContext());

        // Set Adapter
        DepartmentAdapter adapter = new DepartmentAdapter(list);
        recyclerView.setAdapter(adapter);

        return view;
    }
}
