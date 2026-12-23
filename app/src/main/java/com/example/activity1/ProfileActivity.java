package com.example.activity1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
public class ProfileActivity extends AppCompatActivity {
    private User currentUser;
    private EditText etAge;
    private EditText etEmail;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        TextView tvProfileInfo = findViewById(R.id.tv_profile_info);
        etAge = findViewById(R.id.et_age);
        etEmail = findViewById(R.id.et_email);
        Button btnSave = findViewById(R.id.btn_save);
        Button btnCancel = findViewById(R.id.btn_cancel);
        currentUser = getIntent().getParcelableExtra("USER");
        if (currentUser != null) {
            tvProfileInfo.setText("Имя: " + currentUser.getName());
        }
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String newEmail = etEmail.getText().toString().trim();
                if (!newEmail.endsWith("@gmail.com") || newEmail.length() <= 10) {
                    etEmail.setError("Вы не написали @gmail.com");
                    return;
                }
                String ageText = etAge.getText().toString().trim();
                int newAge = ageText.isEmpty() ? 0 : Integer.parseInt(ageText);
                currentUser.setAge(newAge);
                currentUser.setEmail(newEmail);
                Intent returnIntent = new Intent();
                returnIntent.putExtra("UPDATED_USER", currentUser);
                setResult(RESULT_OK, returnIntent);
                finish();
            }
        });
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setResult(RESULT_CANCELED);
                finish();
            }
        });
    }
}