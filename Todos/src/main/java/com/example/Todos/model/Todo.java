package com.example.Todos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Size;

import javax.annotation.processing.Generated;

@Entity
public class Todo {
    Todo(){}
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    int id;
    @Size(min=5,message = "minimum 5 charater required")
    String task;
    Boolean complete;

    public Todo(int i, String deleted, boolean b) {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public Boolean getComplete() {
        return complete;
    }

    public void setComplete(Boolean complete) {
        this.complete = complete;
    }

}
