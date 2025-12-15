package com.example.practice;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MUitems {
    Main main;
    BorderPane root;
    public MUitems(Main main){
        this.main=main;
        createview();
    }
public void createview(){
        root = new BorderPane();
        root.setStyle("-fx-background-color: black;");

        // ===== TOP: Heading =====
        Label heading = new Label("My Uploaded Items");
        heading.setStyle("-fx-text-fill: white; -fx-font-size: 28px; -fx-font-weight: bold;");
        VBox topBox = new VBox(heading);
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(20,0,15,0));
        root.setTop(topBox);

        // ===== CENTER: Scrollable Uploaded Items List =====
        VBox uploadedBox = new VBox(10);
        uploadedBox.setPadding(new Insets(10));
        uploadedBox.setStyle("-fx-background-color: #222;");
        uploadedBox.setAlignment(Pos.TOP_LEFT);

        // Sample uploaded items
        Label item1 = new Label("Item 1: Mathematics Notes");
        item1.setStyle("-fx-text-fill: white; -fx-padding: 5px;");
        Label item2 = new Label("Item 2: Science Project");
        item2.setStyle("-fx-text-fill: white; -fx-padding: 5px;");
        Label item3 = new Label("Item 3: History Assignment");
        item3.setStyle("-fx-text-fill: white; -fx-padding: 5px;");
        Label item4 = new Label("Item 4: English Essay");
        item4.setStyle("-fx-text-fill: white; -fx-padding: 5px;");
        Label item5 = new Label("Item 5: Computer Lab Report");
        item5.setStyle("-fx-text-fill: white; -fx-padding: 5px;");

        // Add items to VBox
        uploadedBox.getChildren().addAll(item1, item2, item3, item4, item5);

        // ScrollPane for uploaded items
        ScrollPane scrollPane = new ScrollPane(uploadedBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background: #222; -fx-border-color: #333;");

        root.setCenter(scrollPane);

        // ===== BOTTOM: Details Button =====
        Button detailsBtn = new Button("Details");
        detailsBtn.setStyle("-fx-background-color: teal; -fx-text-fill: black;");
        detailsBtn.setPrefSize(100, 35);

        HBox bottomBox = new HBox(detailsBtn);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setPadding(new Insets(15,0,15,0));
        root.setBottom(bottomBox);

        // ===== Action for Details Button (Popup) =====
        detailsBtn.setOnAction(e -> {
            Label selected = null;
            if (item1.isFocused()) selected = item1;
            else if (item2.isFocused()) selected = item2;
            else if (item3.isFocused()) selected = item3;
            else if (item4.isFocused()) selected = item4;
            else if (item5.isFocused()) selected = item5;

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Uploaded Item Details");
            alert.setHeaderText(null);
            if (selected != null) {
                alert.setContentText("Details for:\n" + selected.getText());
            } else {
                alert.setContentText("Please select an item first!");
            }
            alert.showAndWait();
        });


    }
    public BorderPane getroot(){
        return root;
    }
}
