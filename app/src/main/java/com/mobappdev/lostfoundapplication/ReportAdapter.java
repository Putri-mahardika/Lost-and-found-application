package com.mobappdev.lostfoundapplication;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class ReportAdapter extends ArrayAdapter<Report> {

    public ReportAdapter(Context context, List<Report> reports) {
        super(context, 0, reports);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_report, parent, false);
        }

        Report report = getItem(position);

        ImageView imgThumb = convertView.findViewById(R.id.imgThumb);
        TextView tvItemName = convertView.findViewById(R.id.tvItemName);
        TextView tvType = convertView.findViewById(R.id.tvType);
        TextView tvLocation = convertView.findViewById(R.id.tvLocation);
        TextView tvDate = convertView.findViewById(R.id.tvDate);

        tvItemName.setText(report.getItemName());
        tvType.setText(report.getReportType().toUpperCase());
        tvType.setTextColor(report.getReportType().equals("Lost")
                ? Color.parseColor("#D32F2F") : Color.parseColor("#2E7D32"));
        tvLocation.setText("Location: " + report.getLocation());
        tvDate.setText(report.getCreatedAt());

        byte[] photo = report.getPhoto();
        imgThumb.setImageBitmap(BitmapFactory.decodeByteArray(photo, 0, photo.length));

        return convertView;
    }
}