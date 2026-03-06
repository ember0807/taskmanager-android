package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AuthActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        AppDb db = AppDb.getInstance(this);
        EditText etLogin = findViewById(R.id.etLogin);
        EditText etPass = findViewById(R.id.etPass);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnReg = findViewById(R.id.btnReg);

        // КНОПКА ВХОДА
        btnLogin.setOnClickListener(v -> {
            String login = etLogin.getText().toString().trim();
            String pass = etPass.getText().toString().trim();

            if (login.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show();
                return;
            }

            // Ищем юзера в БД
            User user = db.appDao().login(login, pass);

            if (user != null) {
                // Если нашли — идем в MainActivity
                Intent intent = new Intent(AuthActivity.this, MainActivity.class);
                intent.putExtra("user_login", user.login);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Неверный логин или пароль", Toast.LENGTH_SHORT).show();
            }
        });

        // КНОПКА РЕГИСТРАЦИИ
        btnReg.setOnClickListener(v -> {
            String login = etLogin.getText().toString().trim();
            String pass = etPass.getText().toString().trim();

            if (login.length() < 3 || pass.length() < 3) {
                Toast.makeText(this, "Минимум 3 символа", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                User newUser = new User();
                newUser.login = login;
                newUser.password = pass;

                db.appDao().registerUser(newUser);
                Toast.makeText(this, "Успешная регистрация! Теперь войдите.", Toast.LENGTH_LONG).show();
            } catch (Exception e) {
                // Если такой логин уже есть (Primary Key), Room выдаст ошибку
                Toast.makeText(this, "Такой логин уже занят", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
