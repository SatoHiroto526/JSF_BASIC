package com.example.controller;

import java.io.Serializable;

import com.example.dto.User;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;

//ログイン用マネージドビーン（バッキングビーン）
@SessionScoped
//指定しない場合、デフォルトでクラス名の1文字目を小文字にした名前がビーン名になる
@Named("loginBean")
@Getter
@Setter
// パッシベーションスコープ（セッションスコープ等）を宣言したビーンはSerializableインターフェースを実装する必要がある
public class LoginBean implements Serializable {

    private final String username = "root";
    private final String password = "root";

    private boolean loggedIn = false;

    private User user = new User();

    //FacesContext：JSFの各種情報にアクセスするためのオブジェクト（フラッシュスコープなど）
    @Inject
    private FacesContext context;

    public String login() {

        if (this.username.equals(user.getUsername()) && this.password.equals(user.getPassword())) {
            this.loggedIn = true;

            //フラッシュスコープにメッセージ設定
            context.getExternalContext().getFlash().put("success", user.getUsername() + "さん、おかえりなさい。");
            //※リダイレクト時のレスポンスコード：302
            //?faces-redirect=trueを指定することで、フォワードではなくリダイレクトになる
            return "home.xhtml?faces-redirect=true";
        } else {
            //h:messageタグ、h:messagesタグに設定するメッセージの設定
            context.addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "ユーザー名またはパスワードが違います", null));
            //純粋にxhtmlファイルを指定した場合、フォワードになる
            return "login.xhtml";
        }
    }
    
}
