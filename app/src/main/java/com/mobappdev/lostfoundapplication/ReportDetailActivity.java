package com.mobappdev.lostfoundapplication;

import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ReportDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_report_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ImageView imgDetail = findViewById(R.id.imgDetail);
        TextView tvType = findViewById(R.id.tvDetailType);
        TextView tvName = findViewById(R.id.tvDetailName);
        TextView tvDate = findViewById(R.id.tvDetailDate);
        TextView tvDescription = findViewById(R.id.tvDetailDescription);
        TextView tvLocation = findViewById(R.id.tvDetailLocation);
        TextView tvContact = findViewById(R.id.tvDetailContact);

        long reportId = getIntent().getLongExtra("report_id", -1);
        Report report = new DatabaseHelper(this).getReportById(reportId);

        if (report == null) {
            Toast.makeText(this, "Report not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        tvType.setText(report.getReportType().toUpperCase());
        tvType.setTextColor(report.getReportType().equals("Lost")
                ? Color.parseColor("#D32F2F") : Color.parseColor("#2E7D32"));
        tvName.setText(report.getItemName());
        tvDate.setText(report.getCreatedAt());
        tvDescription.setText(report.getDescription());
        tvLocation.setText(report.getLocation());
        tvContact.setText(report.getContact());

        byte[] photo = report.getPhoto();
        imgDetail.setImageBitmap(BitmapFactory.decodeByteArray(photo, 0, photo.length));
    }
}