package com.example.controller;

import java.io.Serializable;

import com.example.dto.Todo;
import com.example.repository.TodoRepository;

import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;

@ViewScoped
@Named
@Getter
@Setter
public class AddTodo implements Serializable {

    @Inject
    private LoginBean login;

    @Inject
    private TodoRepository todoRepository;

    @Inject
    private FacesContext context;

    private Todo todo = new Todo();

        public String add() {
        if (!login.isLoggedIn()) {
            //ログインしていない場合、ログイン画面へリダイレクト
            return "login.xhtml?faces-redirect=true";
        }else {
            todoRepository.add(todo);
            //フラッシュスコープにメッセージ設定
            context.getExternalContext().getFlash().put("add", "ToDoを追加しました。");
            return "list.xhtml?faces-redirect=true";
        }
    }
    
}
