package com.example.controller;

import com.example.exception.OriginalException;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@RequestScoped
@Named
public class ExceptionBean {

    // 500エラー発生用メソッド
    public void internalServerErrorExcrption() {
        throw new RuntimeException("内部サーバーエラーを発生させました");
    }

    // 独自例外発生用メソッド
    public void originalExcrption() {
        throw new OriginalException();
    }
    
}
