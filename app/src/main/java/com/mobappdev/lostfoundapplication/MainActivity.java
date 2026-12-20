package com.mobappdev.lostfoundapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    Button btnAddReport;
    ListView listReports;
    TextView tvEmpty;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnAddReport = findViewById(R.id.btnAddReport);
        listReports = findViewById(R.id.listReports);
        tvEmpty = findViewById(R.id.tvEmpty);
        dbHelper = new DatabaseHelper(this);

        btnAddReport.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AddReportActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadReports();
    }

    private void loadReports() {
        List<Report> reports = dbHelper.getAllReports();
        listReports.setAdapter(new ReportAdapter(this, reports));

        tvEmpty.setVisibility(reports.isEmpty() ? View.VISIBLE : View.GONE);

        listReports.setOnItemClickListener((parent, view, position, id) -> {
            Report selected = reports.get(position);
            Intent intent = new Intent(MainActivity.this, ReportDetailActivity.class);
            intent.putExtra("report_id", selected.getId());
            startActivity(intent);
        });
    }
}