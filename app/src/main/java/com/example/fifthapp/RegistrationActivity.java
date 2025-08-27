package com.example.fifthapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.fifthapp.databinding.ActivityRegistrationBinding;
import com.example.fifthapp.databinding.ActivitySplashBinding;

public class RegistrationActivity extends AppCompatActivity {

    private ActivityRegistrationBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegistrationBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        EdgeToEdge.enable(this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        TextWatcher watcher = new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {}
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if(binding.editText1.length() > 0) {
                    binding.textHint1.setAlpha(0);
                } else {
                    binding.textHint1.setAlpha(1);
                }
                if(binding.editText2.length() > 0) {
                    binding.textHint2.setAlpha(0);
                } else {
                    binding.textHint2.setAlpha(1);
                }
            }
        };

        binding.logInButton.setOnClickListener(view -> {
            if (binding.editText1.length() > 0 && binding.editText2.length() > 0) {
                Intent intent = new Intent(RegistrationActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
                Toast.makeText(this, "Вы успешно зарегистрировались", Toast.LENGTH_SHORT).show();
            }
        });

        binding.editText1.addTextChangedListener(watcher);
        binding.editText2.addTextChangedListener(watcher);
    }
}