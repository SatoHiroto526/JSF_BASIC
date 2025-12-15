package com.example.repository;

import java.util.ArrayList;
import java.util.List;

import com.example.dto.Todo;

import jakarta.enterprise.context.ApplicationScoped;
import lombok.Getter;
import lombok.Setter;

@ApplicationScoped
@Getter
@Setter
public class TodoRepository {

    private List<Todo> todoList = new ArrayList<>();

    public List<Todo> findAll() {
        return todoList;
    }

    public Todo findById(int id) {
        return todoList.stream()
                .filter(todo -> todo.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void add(Todo todo) {
        todo.setId(todoList.size() + 1);
        todoList.add(todo);
    }
    
}
