package com.example.practice;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Demo1{

    Main main;
    BorderPane root;
    public Demo1(Main main){
        this.main=main;
        createview();
    }
public void createview(){
        root = new BorderPane();
        root.setStyle("-fx-background-color: black;");

        // ===== TOP: Headings =====
        Label mainHeading = new Label("Student Bazaar");
        mainHeading.setStyle("-fx-text-fill: white; -fx-font-size: 30px; -fx-font-weight: bold;");

        Label subHeading = new Label("Login");
        subHeading.setStyle("-fx-text-fill: white; -fx-font-size: 26px; -fx-font-weight: bold;");

        VBox topBox = new VBox(8, mainHeading, subHeading); // 8px spacing between headings
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(25, 0, 15, 0));

        root.setTop(topBox);

        // ===== CENTER: Login Form =====
        Label emailLabel = new Label("Email:");
        emailLabel.setStyle("-fx-text-fill: white;");

        TextField emailField = new TextField();
        emailField.setPromptText("Enter email");

        Label passwordLabel = new Label("Password:");
        passwordLabel.setStyle("-fx-text-fill: white;");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");

        // ===== Buttons =====
        Button loginBtn = new Button("Login");
        loginBtn.setPrefSize(90, 35);
        loginBtn.setStyle("-fx-background-color: teal; -fx-text-fill: black;");
        loginBtn.setOnAction(e -> {main.showDashboardScreen();});

        Button backBtn = new Button("Back");
        backBtn.setPrefSize(90, 35);
        backBtn.setStyle("-fx-background-color: teal; -fx-text-fill: black;");
        backBtn.setOnAction(e -> {main.showDemo();});

        Button forgotBtn = new Button("Forgot Password?");
        forgotBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: teal;");
        forgotBtn.setOnAction(e -> {main.showForgotPassword();});

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(20);

        grid.add(emailLabel, 0, 0);
        grid.add(emailField, 1, 0);
        grid.add(passwordLabel, 0, 1);
        grid.add(passwordField, 1, 1);

        HBox buttonBox = new HBox(15, loginBtn, backBtn);
        buttonBox.setAlignment(Pos.CENTER_LEFT);
        grid.add(buttonBox, 1, 2);

        HBox forgotBox = new HBox(forgotBtn);
        forgotBox.setAlignment(Pos.CENTER);
        grid.add(forgotBox, 1, 3);

        root.setCenter(grid);


    }
    public BorderPane getroot(){
        return root;
    }
}
