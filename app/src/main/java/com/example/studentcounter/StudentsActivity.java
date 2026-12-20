
package com.example.studentcounter;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.Comparator;

public class StudentsActivity extends AppCompatActivity {

    private ListView listStudents;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_students);

        listStudents = findViewById(R.id.listStudents);
        db = FirebaseFirestore.getInstance();

        loadStudents();
    }

    private void loadStudents() {

        db.collection("students")
                .get()
                .addOnSuccessListener(querySnapshot -> {

                    ArrayList<String> studentList = new ArrayList<>();

                    for (QueryDocumentSnapshot document : querySnapshot) {

                        String id = document.getId();
                        String name = document.getString("name");
                        String section = document.getString("section");

                        studentList.add(
                                id + "\nName: " + name +
                                        "\nSection: " + section
                        );
                    }

                    if (studentList.isEmpty()) {
                        Toast.makeText(this,
                                "No students found",
                                Toast.LENGTH_SHORT).show();
                    }

                    studentList.sort(Comparator.comparingInt(item -> {
                        String id = item.substring(0, item.indexOf("\n"));
                        return Integer.parseInt(
                                id.replace("Student-", "")
                        );
                    }));

                    ArrayAdapter<String> adapter =
                            new ArrayAdapter<>(
                                    this,
                                    android.R.layout.simple_list_item_1,
                                    studentList
                            );

                    listStudents.setAdapter(adapter);
                })
                .addOnFailureListener(error ->
                        Toast.makeText(this,
                                "Error loading students: " +
                                        error.getMessage(),
                                Toast.LENGTH_LONG).show()
                );
    }
}
