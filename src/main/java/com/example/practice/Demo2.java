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

public class Demo2  {

   Main main=new Main();
   BorderPane root;
   public Demo2(Main main){
       this.main=main;
       createview();
   }
public void createview(){
        root = new BorderPane();
        root.setStyle("-fx-background-color: black;");

        // ===== TOP: Headings =====
        Label mainHeading = new Label("Student Bazaar");
        mainHeading.setStyle("-fx-text-fill: white; -fx-font-size: 28px; -fx-font-weight: bold;");

        Label subHeading = new Label("Register");
        subHeading.setStyle("-fx-text-fill: white; -fx-font-size: 22px; -fx-font-weight: bold;");

        VBox topBox = new VBox(8, mainHeading, subHeading); // 8px spacing between headings
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(25, 0, 15, 0));
        root.setTop(topBox);

        // ===== CENTER: Register Form =====
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(12);

        Label nameLabel = new Label("Name:");
        nameLabel.setStyle("-fx-text-fill: white;");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter name");

        Label emailLabel = new Label("Email:");
        emailLabel.setStyle("-fx-text-fill: white;");
        TextField emailField = new TextField();
        emailField.setPromptText("Enter email");

        Label passwordLabel = new Label("Password:");
        passwordLabel.setStyle("-fx-text-fill: white;");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");

        Label phoneLabel = new Label("Phone:");
        phoneLabel.setStyle("-fx-text-fill: white;");
        TextField phoneField = new TextField();
        phoneField.setPromptText("Enter phone");

        Label cnicLabel = new Label("CNIC:");
        cnicLabel.setStyle("-fx-text-fill: white;");
        TextField cnicField = new TextField();
        cnicField.setPromptText("Enter CNIC");

        grid.add(nameLabel, 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(emailLabel, 0, 1);
        grid.add(emailField, 1, 1);
        grid.add(passwordLabel, 0, 2);
        grid.add(passwordField, 1, 2);
        grid.add(phoneLabel, 0, 3);
        grid.add(phoneField, 1, 3);
        grid.add(cnicLabel, 0, 4);
        grid.add(cnicField, 1, 4);

        root.setCenter(grid);

        // ===== BOTTOM: Buttons =====
        Button registerBtn = new Button("Register");
        registerBtn.setPrefSize(90, 35);
        registerBtn.setStyle("-fx-background-color: teal; -fx-text-fill: black;");
        registerBtn.setOnAction(e -> {main.showLoginScreen();});

        Button backBtn = new Button("Back");
        backBtn.setPrefSize(90, 35);
        backBtn.setStyle("-fx-background-color: teal; -fx-text-fill: black;");
        backBtn.setOnAction(e -> {main.showDemo();});

        HBox buttonBox = new HBox(15, registerBtn, backBtn);
        buttonBox.setAlignment(Pos.BOTTOM_RIGHT);
        buttonBox.setPadding(new Insets(0, 20, 20, 0));

        root.setBottom(buttonBox);


    }
    public BorderPane getroot(){
       return root;
    }
}
