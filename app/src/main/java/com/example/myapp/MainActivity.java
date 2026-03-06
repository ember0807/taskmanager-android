package com.example.myapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private AppDb db;
    private String currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = AppDb.getInstance(this);
        currentUser = getIntent().getStringExtra("user_login");

        RecyclerView rv = findViewById(R.id.recyclerView);
        rv.setLayoutManager(new LinearLayoutManager(this));

        FloatingActionButton fab = findViewById(R.id.fabAdd);

        refreshTasks();

        fab.setOnClickListener(v -> {
            View view = getLayoutInflater().inflate(R.layout.dialog_add_task, null);
            EditText etTitle = view.findViewById(R.id.etTaskTitle);
            EditText etDesc = view.findViewById(R.id.etTaskDesc);
            Spinner spinner = view.findViewById(R.id.spinnerStatus);

            // Прячем выбор статуса при создании новой задачи
            spinner.setVisibility(View.GONE);

            // view.findViewById(R.id.tvStatusLabel).setVisibility(View.GONE);

            new AlertDialog.Builder(this)
                    .setTitle("Новая задача")
                    .setView(view)
                    .setPositiveButton("Добавить", (dialog, which) -> {
                        Task t = new Task();
                        t.title = etTitle.getText().toString();
                        t.description = etDesc.getText().toString();
                        t.status = "Новая";
                        t.userLogin = currentUser;
                        db.appDao().addTask(t);
                        refreshTasks();
                    })
                    .setNegativeButton("Отмена", null)
                    .show();
        });
    }

    private void showEditDialog(Task task) {
        View view = getLayoutInflater().inflate(R.layout.dialog_add_task, null);
        EditText etTitle = view.findViewById(R.id.etTaskTitle);
        EditText etDesc = view.findViewById(R.id.etTaskDesc);
        Spinner spinner = view.findViewById(R.id.spinnerStatus);

        etTitle.setText(task.title);
        etDesc.setText(task.description);

        String[] statuses = {"Новая", "Выполнена", "Удалена"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, statuses);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(spinnerAdapter);

        for (int i = 0; i < statuses.length; i++) {
            if (statuses[i].equals(task.status)) spinner.setSelection(i);
        }

        new AlertDialog.Builder(this)
                .setTitle("Редактировать задачу")
                .setView(view)
                .setPositiveButton("Сохранить", (dialog, which) -> {
                    task.title = etTitle.getText().toString();
                    task.description = etDesc.getText().toString();
                    task.status = spinner.getSelectedItem().toString();

                    db.appDao().updateTask(task);
                    refreshTasks();
                })
                .setNeutralButton("Удалить совсем", (dialog, which) -> {
                    db.appDao().deleteTask(task);
                    refreshTasks();
                })
                .setNegativeButton("Отмена", null)
                .show();
    }

    private void refreshTasks() {
        List<Task> tasks = db.appDao().getTasksForUser(currentUser);
        RecyclerView rv = findViewById(R.id.recyclerView);
        // ПЕРЕДАЕМ showEditDialog в адаптер, чтобы он мог его вызвать!
        rv.setAdapter(new TaskAdapter(tasks, this::showEditDialog));
    }
}
