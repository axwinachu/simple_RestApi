package com.example.Todos.service;

import com.example.Todos.model.Todo;
import com.example.Todos.repository.TodoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    @Autowired
    TodoRepo repo;
    public Todo addTask(Todo todo) {
        return repo.save(todo);
    }

    public List<Todo> getTask() {
        return repo.findAll();
    }

    public Todo update(Todo todo) {
        return repo.save(todo);
    }
    public void del(int id){
        repo.deleteById(id);
    }

}
