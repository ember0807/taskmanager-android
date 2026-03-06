package com.example.myapp;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tasks")
public class Task {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String title;
    public String description;
    public String status; // "Новая", "Выполнена", "Удалена"
    public String userLogin;
}

