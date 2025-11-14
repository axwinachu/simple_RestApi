package com.example.Todos.controll;

import com.example.Todos.model.Todo;
import com.example.Todos.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todo")
public class TodoControll {
    @Autowired
    TodoService service;
    @PostMapping("/addTask")
    public Todo addTask(@RequestBody Todo todo){
       return service.addTask(todo);
    }
    @GetMapping("/getTask")
    public List<Todo> getinfo(){
        return service.getTask();
    }
    @PutMapping("/update")
    public Todo update(@RequestBody Todo todo){
        return service.update(todo);
    }
    @DeleteMapping("/delete/{id}")
    public void delet(@PathVariable int id){
        service.del(id);
    }

}
