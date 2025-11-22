package com.example.sqliteapplication;

// REMOVED: import static android.os.Build.VERSION_CODES_FULL.R;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class StudentDetails extends AppCompatActivity {
    EditText idNumber, course, completionYear;
    Button btninsert, btnview, btnDisplay;
    DBHelper DB;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        // This will now correctly reference your project's R file
        setContentView(R.layout.activity_student_details);

        idNumber = findViewById(R.id.idNumber);
        course = findViewById(R.id.course);
        completionYear = findViewById(R.id.completionYear);
        btninsert = findViewById(R.id.btninsert);
        btnview = findViewById(R.id.btnview);
        btnDisplay = findViewById(R.id.btnDisplay);



        DB = new DBHelper(this);

        btninsert.setOnClickListener(v -> {
            String idNumberTxt = idNumber.getText().toString();
            String courseTxt = course.getText().toString();
            String completionYearTxt = completionYear.getText().toString();

            Boolean checkinsertdata = DB.insertStudentData(idNumberTxt, courseTxt, completionYearTxt);
            if (checkinsertdata == true) {
                Toast.makeText(StudentDetails.this, "New Entry Inserted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(StudentDetails.this, "New Entry Not Inserted", Toast.LENGTH_SHORT).show();
            }
        });

        btnview.setOnClickListener(v -> {
            Cursor res = DB.getAllStudentData();
            if (res.getCount() == 0) {
                Toast.makeText(StudentDetails.this, "No Entry Exists", Toast.LENGTH_SHORT).show();
            } else {
                StringBuffer buffer = new StringBuffer();
                while (res.moveToNext()) {
                    // Corrected to match the StudentDetails table columns
                    buffer.append("ID Number : " + res.getString(0) + "\n");
                    buffer.append("Course : " + res.getString(1) + "\n");
                    buffer.append("Completion Year : " + res.getString(2) + "\n\n");
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(StudentDetails.this);
                builder.setCancelable(true);
                builder.setTitle("Student Details");
                builder.setMessage(buffer.toString());
                builder.show();
            }
        });

        btnDisplay.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDetails.this, Display.class);
            startActivity(intent);
        });
    }
}
