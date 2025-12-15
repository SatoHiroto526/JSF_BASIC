package com.example.controller;

import java.io.Serializable;
import java.util.List;

import com.example.dto.TableDto;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.Part;
import lombok.Getter;
import lombok.Setter;

@ViewScoped
@Named("homeBean")
@Getter
@Setter
// パッシベーションスコープ（ビュースコープ等）を宣言したビーンはSerializableインターフェースを実装する必要がある
public class HomeBean implements Serializable {
    
    @Inject
    private LoginBean login;

    private String outputText = "これは<b>h:outputText</b>です。";

    private String outputLabel = "これはh:outputLabelです。";

    private String outputFormat = "h:outputFormat";

    private String outputLink = "https://jakarta.ee/ja/";

    private String inputText;
    private String inputTextarea;
    private String inputSecret;
    private String inputHidden = "これはinputHiddenです。";
    private Part inputFile;

    private List<String> items = List.of("JSF", "JAX-RS", "CDI", "EJB", "JPA", "JBatch");

    private String selectOneRadio;
    private String selectOneListbox;
    private String selectOneMenu;

    private List<String> selectManyCheckbox;
    private List<String> selectManyListbox;
    private List<String> selectManyMenu;

    private List<TableDto> tableList = List.of(
            new TableDto(){{
                setId(1);
                setFramework("JSF");
            }},
            new TableDto(){{
                setId(2);
                setFramework("JAX-RS");
            }},
            new TableDto(){{
                setId(3);
                setFramework("CDI");
            }},
            new TableDto(){{
                setId(4);
                setFramework("EJB");
            }},
            new TableDto(){{
                setId(5);
                setFramework("JPA");
            }},
            new TableDto(){{
                setId(6);
                setFramework("JBatch");
            }}
    );

    public String goList() {
        if (!login.isLoggedIn()) {
            //ログインしていない場合、ログイン画面へリダイレクト
            return "login.xhtml?faces-redirect=true";
        }else {
            return "list.xhtml";
        }
    }

    public String submitForm(){

        if (!login.isLoggedIn()) {
            //ログインしていない場合、ログイン画面へリダイレクト
            return "login.xhtml?faces-redirect=true";
        }else {

            System.out.println("inputText:" + inputText);
            System.out.println("inputTextarea:" + inputTextarea);
            System.out.println("inputSecret:" + inputSecret);
            System.out.println("inputHidden:" + inputHidden);
            System.out.println("ファイル名:" + inputFile.getSubmittedFileName());
            System.out.println("ファイルサイズ:" + inputFile.getSize() + "バイト");

            return "home.xhtml";
        }

    }

    public String submitChoiceForm() {
        if (!login.isLoggedIn()) {
            //ログインしていない場合、ログイン画面へリダイレクト
            return "login.xhtml?faces-redirect=true";
        }else {

            System.out.println("selectOneRadio:" + selectOneRadio);
            System.out.println("selectOneListbox:" + selectOneListbox);
            System.out.println("selectOneMenu:" + selectOneMenu);

            return "home.xhtml";
        }
    }

    public String submitManyChoiceForm() {
        if (!login.isLoggedIn()) {
            //ログインしていない場合、ログイン画面へリダイレクト
            return "login.xhtml?faces-redirect=true";
        }else {

            System.out.println("selectManyCheckbox:");
            for(String item : selectManyCheckbox) {
                System.out.println(item);
            }

            System.out.println("selectManyListbox:");
            for(String item : selectManyListbox) {
                System.out.println(item);
            }

            System.out.println("selectManyMenu:");
            for(String item : selectManyMenu) {
                System.out.println(item);
            }

            return "home.xhtml";
        }
    }
    
}
