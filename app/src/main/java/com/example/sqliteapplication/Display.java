package com.example.sqliteapplication;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Display extends AppCompatActivity {

    DBHelper DB;
    TextView studentDetailsText, academicDetailsText;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_display);

        // Initialize DB and Views
        DB = new DBHelper(this);
        studentDetailsText = findViewById(R.id.studentDetailsText);
        academicDetailsText = findViewById(R.id.academicDetailsText);

        loadStudentDetails();
        loadAcademicDetails();
    }

    private void loadStudentDetails() {
        Cursor personalData = DB.getdata();
        StringBuilder buffer = new StringBuilder();

        if (personalData.getCount() == 0) {
            buffer.append("No personal details found.");
        } else {
            while (personalData.moveToNext()) {
                buffer.append("• Name: ").append(personalData.getString(0)).append("\n")
                        .append("• Contact: ").append(personalData.getString(1)).append("\n")
                        .append("• DOB: ").append(personalData.getString(2)).append("\n\n");
            }
        }

        personalData.close();
        studentDetailsText.setText(buffer.toString());
    }

    private void loadAcademicDetails() {
        Cursor academicData = DB.getAllStudentData();
        StringBuilder buffer = new StringBuilder();

        if (academicData.getCount() == 0) {
            buffer.append("No academic details found.");
        } else {
            while (academicData.moveToNext()) {
                buffer.append("• ID Number: ").append(academicData.getString(0)).append("\n")
                        .append("• Course: ").append(academicData.getString(1)).append("\n")
                        .append("• Year of Completion: ").append(academicData.getString(2)).append("\n\n");
            }
        }

        academicData.close();
        academicDetailsText.setText(buffer.toString());
    }
}
