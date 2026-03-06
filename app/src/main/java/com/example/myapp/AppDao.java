package com.example.myapp;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface AppDao {
    @Insert
    void registerUser(User user);

    @Query("SELECT * FROM users WHERE login = :login AND password = :password LIMIT 1")
    User login(String login, String password);

    @Insert
    void addTask(Task task);

    @Query("SELECT * FROM tasks WHERE userLogin = :login")
    List<Task> getTasksForUser(String login);

    @Update
    void updateTask(Task task);

    @Delete
    void deleteTask(Task task);

}
