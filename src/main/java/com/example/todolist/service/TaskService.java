package com.example.todolist.service;

import com.example.todolist.Model.TodoTask;
import com.example.todolist.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;

    public List<TodoTask> getAllTasks() {
        return taskRepository.findAll();
    }

    public void createTask(String taskName) {
        TodoTask todoTask = new TodoTask();
        todoTask.setTaskName(taskName);
        todoTask.setCompleted(false);
        taskRepository.save(todoTask);
    }

    public void deleteTask(int id) {
        taskRepository.deleteById(id);
    }

    public void toggleTask(int id) {
        TodoTask todoTask = taskRepository.findById(id).orElseThrow(()-> new RuntimeException("user not found"));
        todoTask.setCompleted(!todoTask.getCompleted());
        taskRepository.save(todoTask);
    }

    public void updateTask(int id,String updatetask) {
        TodoTask todoTask =taskRepository.findById(id).orElseThrow(()-> new RuntimeException("user not found"));
        todoTask.setTaskName(updatetask);
        taskRepository.save(todoTask);
    }
}
