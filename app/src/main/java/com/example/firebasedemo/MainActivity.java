package com.example.firebasedemo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    private EditText note ;
    private Button Add , GoBack ;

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

        note = findViewById(R.id.Note) ;
        Add = findViewById(R.id.add) ;
        GoBack = findViewById(R.id.back) ;

        GoBack.setOnClickListener((v) -> {
        FirebaseAuth.getInstance().signOut();
        startActivity(new Intent(MainActivity.this ,StartActivity.class));

        });

        Add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String note_text = note.getText().toString() ;
                if (note_text.isEmpty())
                {
                    Toast.makeText(MainActivity.this, "empty field .." , Toast.LENGTH_SHORT).show();
                }
                FirebaseDatabase.getInstance().getReference().push().child("notes").setValue(note_text) ;
            }
        });

    }
}