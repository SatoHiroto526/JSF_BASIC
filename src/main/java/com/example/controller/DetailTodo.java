package com.example.controller;

import com.example.dto.Todo;
import com.example.repository.TodoRepository;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.context.ExternalContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;

@RequestScoped
@Named
@Getter
@Setter
public class DetailTodo {

    @Inject
    private ExternalContext externalContext;

    @Inject
    private LoginBean login;

    @Inject
    private TodoRepository todoRepository;

    private Todo todo = new Todo();

    // @PostConstructで画面遷移時にメソッドを実行
    // 本クラスがnewされるタイミングでinitメソッドが実行される
    @PostConstruct
    public void init() {
        findById();
    }

    public String findById() {
        if (!login.isLoggedIn()) {
            //ログインしていない場合、ログイン画面へリダイレクト
            return "login.xhtml?faces-redirect=true";
        }else {
            // IDパラメータからToDoを取得
            todo = todoRepository.findById(Integer.parseInt(externalContext.getRequestParameterMap().get("id")));
            return "detailTodo.xhtml";
        }
    }
    
    
}
