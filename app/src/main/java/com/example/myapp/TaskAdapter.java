package com.example.myapp;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {
    private List<Task> tasks;
    private OnTaskClickListener clickListener;

    // Интерфейс для обработки нажатий
    public interface OnTaskClickListener {
        void onTaskClick(Task task);
    }

    public TaskAdapter(List<Task> tasks, OnTaskClickListener clickListener) {
        this.tasks = tasks;
        this.clickListener = clickListener;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = tasks.get(position);
        holder.title.setText(task.title);
        holder.desc.setText(task.description);
        holder.status.setText("Статус: " + task.status);

        // --- ЛОГИКА СТИЛЕЙ ---
        if ("Выполнена".equals(task.status)) {
            holder.status.setTextColor(Color.parseColor("#2E7D32")); // Темно-зеленый
            holder.title.setPaintFlags(0);
            holder.title.setAlpha(0.6f); // Немного прозрачности для выполненных
        } else if ("Удалена".equals(task.status)) {
            holder.status.setTextColor(Color.RED);
            // ЗАЧЕРКИВАНИЕ
            holder.title.setPaintFlags(holder.title.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            holder.title.setAlpha(0.4f);
        } else { // "Новая"
            holder.status.setTextColor(Color.parseColor("#6200EE"));
            holder.title.setPaintFlags(0);
            holder.title.setAlpha(1.0f);
            holder.title.setTypeface(null, Typeface.BOLD); // Жирный шрифт
        }

        // Обработка нажатия на всю карточку
        holder.itemView.setOnClickListener(v -> clickListener.onTaskClick(task));
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView title, desc, status;
        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tvTitle);
            desc = itemView.findViewById(R.id.tvDesc);
            status = itemView.findViewById(R.id.tvStatus);
        }
    }
}
