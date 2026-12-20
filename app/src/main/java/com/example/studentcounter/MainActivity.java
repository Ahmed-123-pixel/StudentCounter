package com.example.studentcounter;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private EditText etStudentName, etSection;
    private Button btnSave, btnViewStudents;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = FirebaseFirestore.getInstance();

        etStudentName = findViewById(R.id.etStudentName);
        etSection = findViewById(R.id.etSection);
        btnSave = findViewById(R.id.btnSave);
        btnViewStudents = findViewById(R.id.btnViewStudents);

        btnSave.setOnClickListener(v -> saveStudent());

        btnViewStudents.setOnClickListener(v ->
                startActivity(new android.content.Intent(
                        MainActivity.this, StudentsActivity.class
                ))
        );
    }

    private void saveStudent() {

        String name = etStudentName.getText().toString().trim();
        String section = etSection.getText().toString().trim();

        if (name.isEmpty() || section.isEmpty()) {
            Toast.makeText(this,
                    "Please enter both name and section",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        btnSave.setEnabled(false);

        DocumentReference counterRef =
                db.collection("metadata").document("studentCounter");

        db.runTransaction(transaction -> {

            com.google.firebase.firestore.DocumentSnapshot snapshot =
                    transaction.get(counterRef);

            long currentCount = 0;

            if (snapshot.exists() && snapshot.getLong("count") != null) {
                currentCount = snapshot.getLong("count");
            }

            long nextNumber = currentCount + 1;

            String studentId = String.format(
                    Locale.US, "Student-%02d", nextNumber
            );

            DocumentReference studentRef =
                    db.collection("students").document(studentId);

            Map<String, Object> student = new HashMap<>();
            student.put("name", name);
            student.put("section", section);

            transaction.set(studentRef, student);

            Map<String, Object> counterData = new HashMap<>();
            counterData.put("count", nextNumber);

            transaction.set(counterRef, counterData);

            return studentId;

        }).addOnSuccessListener(studentId -> {

            Toast.makeText(this,
                    "Student saved: " + studentId,
                    Toast.LENGTH_LONG).show();

            etStudentName.setText("");
            etSection.setText("");
            btnSave.setEnabled(true);

        }).addOnFailureListener(error -> {

            Toast.makeText(this,
                    "Error: " + error.getMessage(),
                    Toast.LENGTH_LONG).show();

            btnSave.setEnabled(true);
        });
    }
}
