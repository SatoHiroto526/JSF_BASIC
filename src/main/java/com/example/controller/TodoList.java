package com.example.controller;

import java.util.ArrayList;
import java.util.List;

import com.example.dto.Todo;
import com.example.repository.TodoRepository;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;

@RequestScoped
@Named
@Getter
@Setter
public class TodoList {

    @Inject
    private LoginBean login;

    @Inject
    private TodoRepository todoRepository;

    private List<Todo> todoList = new ArrayList<>();

    // @PostConstructで画面遷移時にメソッドを実行
    // 本クラスがnewされるタイミングでinitメソッドが実行される
    @PostConstruct
    public void init() {
        findAll();
    }

    public String findAll() {
        if (!login.isLoggedIn()) {
            //ログインしていない場合、ログイン画面へリダイレクト
            return "login.xhtml?faces-redirect=true";
        }else {
            todoList = todoRepository.findAll();
            return "list.xhtml";
        }
    }
    
}
