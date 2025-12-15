package com.example.practice;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class updateprof {

    Main main;
    BorderPane root;
public updateprof(Main main){
    this.main=main;
    createview();
}
public void createview(){
        root = new BorderPane();
        root.setStyle("-fx-background-color: black;");

        // ===== TOP: Heading =====
        Label heading = new Label("Update Profile");
        heading.setStyle("-fx-text-fill: white; -fx-font-size: 28px; -fx-font-weight: bold;");
        VBox topBox = new VBox(heading);
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(20,0,20,0));
        root.setTop(topBox);

        // ===== CENTER: Update Form =====
        VBox centerBox = new VBox(20);
        centerBox.setAlignment(Pos.TOP_CENTER);

        // Profile Circle (Avatar) centered
        Circle profileCircle = new Circle(50, Color.GRAY);
        StackPane profilePane = new StackPane(profileCircle);
        profilePane.setAlignment(Pos.CENTER);
        centerBox.getChildren().add(profilePane);

        // GridPane for labels and text fields
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(15);

        // Name
        Label nameLabel = new Label("Name");
        nameLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Label nameColon = new Label(":");
        nameColon.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        TextField nameField = new TextField("John Doe");
        grid.add(nameLabel, 0, 0);
        grid.add(nameColon, 1, 0);
        grid.add(nameField, 2, 0);

        // Email
        Label emailLabel = new Label("Email");
        emailLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Label emailColon = new Label(":");
        emailColon.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        TextField emailField = new TextField("john.doe@example.com");
        grid.add(emailLabel, 0, 1);
        grid.add(emailColon, 1, 1);
        grid.add(emailField, 2, 1);

        // Phone
        Label phoneLabel = new Label("Phone");
        phoneLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Label phoneColon = new Label(":");
        phoneColon.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        TextField phoneField = new TextField("0300-1234567");
        grid.add(phoneLabel, 0, 2);
        grid.add(phoneColon, 1, 2);
        grid.add(phoneField, 2, 2);

        centerBox.getChildren().add(grid);

        // Confirm Button
        Button confirmBtn = new Button("Confirm");
        confirmBtn.setStyle("-fx-background-color: teal; -fx-text-fill: black;");
        confirmBtn.setPrefSize(120, 35);
        confirmBtn.setOnAction(e -> {main.showProfileScreen();});
        HBox buttonBox = new HBox(confirmBtn);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(20,0,0,0));

        centerBox.getChildren().add(buttonBox);
        root.setCenter(centerBox);



    }
    public BorderPane getroot(){
    return root;
    }
}
