package com.example.practice;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class Prof {
    Main main;
    BorderPane root;
public Prof(Main main){
    this.main=main;
    createview();
}
public void createview(){
        root = new BorderPane();
        root.setStyle("-fx-background-color: black;");

        // ===== TOP: Heading =====
        Label heading = new Label("Profile");
        heading.setStyle("-fx-text-fill: white; -fx-font-size: 28px; -fx-font-weight: bold;");
        VBox topBox = new VBox(heading);
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(20,0,20,0));
        root.setTop(topBox);

        // ===== CENTER: Profile Info =====
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(15);

        // Profile Circle
        Circle profileCircle = new Circle(50, Color.GRAY);
        StackPane profilePane = new StackPane(profileCircle);
        profilePane.setAlignment(Pos.CENTER);
        grid.add(profilePane, 0, 0, 3, 1); // span three columns

        // Individual labels
        Label nameLabel = new Label("Name");
        nameLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Label nameColon = new Label(":");
        nameColon.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Label nameValue = new Label("John Doe");
        nameValue.setStyle("-fx-text-fill: white;");

        Label emailLabel = new Label("Email");
        emailLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Label emailColon = new Label(":");
        emailColon.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Label emailValue = new Label("john.doe@example.com");
        emailValue.setStyle("-fx-text-fill: white;");

        Label cnicLabel = new Label("CNIC");
        cnicLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Label cnicColon = new Label(":");
        cnicColon.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Label cnicValue = new Label("12345-1234567-1");
        cnicValue.setStyle("-fx-text-fill: white;");

        Label phoneLabel = new Label("Phone");
        phoneLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Label phoneColon = new Label(":");
        phoneColon.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Label phoneValue = new Label("0300-1234567");
        phoneValue.setStyle("-fx-text-fill: white;");

        Label creditLabel = new Label("Credit Points");
        creditLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Label creditColon = new Label(":");
        creditColon.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Label creditValue = new Label("150");
        creditValue.setStyle("-fx-text-fill: white;");

        Label ratingLabel = new Label("Rating");
        ratingLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Label ratingColon = new Label(":");
        ratingColon.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Label ratingValue = new Label("4.5");
        ratingValue.setStyle("-fx-text-fill: white;");

        Label regDateLabel = new Label("Registration Date");
        regDateLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Label regDateColon = new Label(":");
        regDateColon.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Label regDateValue = new Label("01-Jan-2025");
        regDateValue.setStyle("-fx-text-fill: white;");

        // Add all labels to grid
        grid.add(nameLabel, 0, 1);
        grid.add(nameColon, 1, 1);
        grid.add(nameValue, 2, 1);

        grid.add(emailLabel, 0, 2);
        grid.add(emailColon, 1, 2);
        grid.add(emailValue, 2, 2);

        grid.add(cnicLabel, 0, 3);
        grid.add(cnicColon, 1, 3);
        grid.add(cnicValue, 2, 3);

        grid.add(phoneLabel, 0, 4);
        grid.add(phoneColon, 1, 4);
        grid.add(phoneValue, 2, 4);

        grid.add(creditLabel, 0, 5);
        grid.add(creditColon, 1, 5);
        grid.add(creditValue, 2, 5);

        grid.add(ratingLabel, 0, 6);
        grid.add(ratingColon, 1, 6);
        grid.add(ratingValue, 2, 6);

        grid.add(regDateLabel, 0, 7);
        grid.add(regDateColon, 1, 7);
        grid.add(regDateValue, 2, 7);

        // Update Profile Button
        Button updateBtn = new Button("Update Profile");
        updateBtn.setStyle("-fx-background-color: teal; -fx-text-fill: black;");
        updateBtn.setPrefSize(150, 35);
        updateBtn.setOnAction(e -> {main.showUpdateProfile();});
        HBox buttonBox = new HBox(updateBtn);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(20,0,0,0));

        VBox centerBox = new VBox(10, grid, buttonBox);
        centerBox.setAlignment(Pos.CENTER);
        root.setCenter(centerBox);


    }
    public BorderPane getroot(){
    return root;
    }
}
