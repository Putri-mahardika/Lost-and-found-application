package com.mobappdev.lostfoundapplication;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddReportActivity extends AppCompatActivity {

    EditText etItemName, etDescription, etLocation, etContact;
    RadioGroup rgType;
    ImageView imgPhoto;
    Button btnTakePhoto, btnSubmit;

    Bitmap photoBitmap = null;
    DatabaseHelper dbHelper;

    // Activity Result API (replaces startActivityForResult / onActivityResult)
    ActivityResultLauncher<Intent> cameraLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK
                        && result.getData() != null
                        && result.getData().getExtras() != null) {
                    photoBitmap = (Bitmap) result.getData().getExtras().get("data");
                    imgPhoto.setImageBitmap(photoBitmap);
                } else {
                    Toast.makeText(this, "Camera Canceled", Toast.LENGTH_SHORT).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_report);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etItemName = findViewById(R.id.etItemName);
        etDescription = findViewById(R.id.etDescription);
        etLocation = findViewById(R.id.etLocation);
        etContact = findViewById(R.id.etContact);
        rgType = findViewById(R.id.rgType);
        imgPhoto = findViewById(R.id.imgPhoto);
        btnTakePhoto = findViewById(R.id.btnTakePhoto);
        btnSubmit = findViewById(R.id.btnSubmit);
        dbHelper = new DatabaseHelper(this);

        btnTakePhoto.setOnClickListener(v -> openCamera());
        btnSubmit.setOnClickListener(v -> submitReport());
    }

    private void openCamera() {
        Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        try {
            cameraLauncher.launch(cameraIntent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No camera app found", Toast.LENGTH_SHORT).show();
        }
    }

    private boolean validateForm() {
        boolean valid = true;

        if (etItemName.getText().toString().trim().isEmpty()) {
            etItemName.setError("Item name is required");
            valid = false;
        }
        if (rgType.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Please choose a report type", Toast.LENGTH_SHORT).show();
            valid = false;
        }
        if (etDescription.getText().toString().trim().isEmpty()) {
            etDescription.setError("Description is required");
            valid = false;
        }
        if (etLocation.getText().toString().trim().isEmpty()) {
            etLocation.setError("Location is required");
            valid = false;
        }
        if (etContact.getText().toString().trim().isEmpty()) {
            etContact.setError("Contact information is required");
            valid = false;
        }
        if (photoBitmap == null) {
            Toast.makeText(this, "Please take a photo of the item", Toast.LENGTH_SHORT).show();
            valid = false;
        }
        return valid;
    }

    private void submitReport() {
        if (!validateForm()) {
            return;
        }

        String itemName = etItemName.getText().toString().trim();
        String type = (rgType.getCheckedRadioButtonId() == R.id.rbLost) ? "Lost" : "Found";
        String description = etDescription.getText().toString().trim();
        String location = etLocation.getText().toString().trim();
        String contact = etContact.getText().toString().trim();

        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        photoBitmap.compress(Bitmap.CompressFormat.JPEG, 90, stream);
        byte[] photoBytes = stream.toByteArray();

        String createdAt = new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
                .format(new Date());

        Report report = new Report(itemName, type, description, location,
                contact, photoBytes, createdAt);
        long newId = dbHelper.insertReport(report);

        if (newId != -1) {
            Toast.makeText(this, "Report saved!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Failed to save report", Toast.LENGTH_SHORT).show();
        }
    }
}