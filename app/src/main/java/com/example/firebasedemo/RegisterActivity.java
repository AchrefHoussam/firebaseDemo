package com.example.firebasedemo;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class RegisterActivity extends AppCompatActivity {
private EditText mail, pass ;
private Button register ;
private FirebaseAuth firebaseAuth ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        firebaseAuth = FirebaseAuth.getInstance() ;
        mail = findViewById(R.id.registerMail) ;
        pass = findViewById(R.id.registerPass) ;
        register = findViewById(R.id.registerButton) ;
         register.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View v) {
                 String mailText = mail.getText().toString() ;
                 String passText = pass.getText().toString() ;
                 if (TextUtils.isEmpty(mailText)  || (TextUtils.isEmpty(passText)))
                     Toast.makeText(RegisterActivity.this, "empty fields" , Toast.LENGTH_SHORT).show();
                 firebaseAuth.createUserWithEmailAndPassword(mailText ,passText).addOnCompleteListener(RegisterActivity.this ,new OnCompleteListener<AuthResult>() {
                     @Override
                     public void onComplete(@NonNull Task<AuthResult> task) {
                         if(task.isSuccessful())
                         {
                             Toast.makeText(RegisterActivity.this, "regitered successfuly", Toast.LENGTH_SHORT).show();
                             startActivity(new Intent(RegisterActivity.this , MainActivity.class));
                             finish();
                         }

                         else Toast.makeText(RegisterActivity.this , "error regitring" ,Toast.LENGTH_SHORT ).show();
                     }
                 });
             }
         });

    }
}