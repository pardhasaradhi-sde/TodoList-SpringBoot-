package com.example.todolist.controller;


import com.example.todolist.Model.TodoTask;
import com.example.todolist.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @GetMapping
    public String getTasks(Model model)
    {
        List<TodoTask> taskList=taskService.getAllTasks();
        model.addAttribute("taskList",taskList);
        return "tasks";
    }

    @PostMapping
    public String createTask(@RequestParam String taskName)
    {
        taskService.createTask(taskName);
        return "redirect:/tasks";
    }

    @GetMapping("/{id}/delete")
    public String deleteTask(@PathVariable int id)
    {
        taskService.deleteTask(id);
        return "redirect:/tasks";
    }

    @GetMapping("/{id}/toggle")
    public String toggleTask(@PathVariable int id)
    {
        taskService.toggleTask(id);
        return "redirect:/tasks";
    }

    @GetMapping("/{id}/update")
    public String updateTask(@PathVariable int id,@RequestParam String updatetask)
    {
        taskService.updateTask(id,updatetask);
        return "redirect:/tasks";
    }

}
