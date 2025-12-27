package com.example.todolist.repository;

import com.example.todolist.Model.TodoTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<TodoTask,Integer> {

}
