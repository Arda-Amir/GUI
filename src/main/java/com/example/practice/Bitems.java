package com.example.practice;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class Bitems  {
    Main main;
    BorderPane root;
    public Bitems(Main main){
        this.main=main;
        createview();
    }
public void createview(){
        root = new BorderPane();
        root.setStyle("-fx-background-color: black;");

        // ===== TOP: Heading =====
        Label heading = new Label("Browse Items");
        heading.setStyle("-fx-text-fill: white; -fx-font-size: 28px; -fx-font-weight: bold;");
        VBox topBox = new VBox(heading);
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(20,0,15,0));
        root.setTop(topBox);

        // ===== CENTER: Search + Items =====
        VBox centerBox = new VBox(20);
        centerBox.setAlignment(Pos.TOP_CENTER);

        // Search Box
        HBox searchBox = new HBox(10);
        searchBox.setAlignment(Pos.CENTER);
        TextField searchField = new TextField();
        searchField.setPromptText("Search items...");
        searchField.setPrefWidth(200);
        Button searchBtn = new Button("Search");
        searchBtn.setStyle("-fx-background-color: teal; -fx-text-fill: black;");
        searchBtn.setPrefSize(80, 30);
        searchBox.getChildren().addAll(searchField, searchBtn);

        centerBox.getChildren().add(searchBox);

        // ScrollPane for items
        VBox itemsBox = new VBox(15);
        itemsBox.setPadding(new Insets(10));
        itemsBox.setStyle("-fx-background-color: #1c1c1c;");

        // Explicitly add items
        Label item1 = new Label("Laptop");
        item1.setStyle("-fx-text-fill: white;");
        Label item2 = new Label("Phone");
        item2.setStyle("-fx-text-fill: white;");
        Label item3 = new Label("Book");
        item3.setStyle("-fx-text-fill: white;");

        itemsBox.getChildren().addAll(item1, item2, item3);

        ScrollPane scrollPane = new ScrollPane(itemsBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefViewportHeight(300);

        centerBox.getChildren().add(scrollPane);

        // ===== BOTTOM: Details & Purchase Buttons =====
        HBox buttonBox = new HBox(20);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(15,0,0,0));

        Button detailsBtn = new Button("Details");
        detailsBtn.setStyle("-fx-background-color: teal; -fx-text-fill: black;");
        detailsBtn.setPrefSize(100, 35);

        Button purchaseBtn = new Button("Purchase");
        purchaseBtn.setStyle("-fx-background-color: teal; -fx-text-fill: black;");
        purchaseBtn.setPrefSize(100, 35);

        buttonBox.getChildren().addAll(detailsBtn, purchaseBtn);
        centerBox.getChildren().add(buttonBox);

        root.setCenter(centerBox);

        // ===== Purchase Button Action =====
        purchaseBtn.setOnAction(e -> {
            // Create a new popup stage
            Stage popup = new Stage();
            popup.initModality(Modality.APPLICATION_MODAL);
            popup.setTitle("Confirm Purchase");

            Label question = new Label("Are you sure you want to purchase this item?");
            question.setStyle("-fx-text-fill: black; -fx-font-size: 14px;");
            question.setWrapText(true);

            Button yesBtn = new Button("Yes");
            yesBtn.setStyle("-fx-background-color: teal; -fx-text-fill: black;");
            yesBtn.setPrefSize(70, 30);
            yesBtn.setOnAction(ev -> {
                popup.close();
                main.showPurchase();
                System.out.println("Yes clicked: proceed to next screen");
            });

            Button noBtn = new Button("No");
            noBtn.setStyle("-fx-background-color: teal; -fx-text-fill: black;");
            noBtn.setPrefSize(70, 30);
            noBtn.setOnAction(ev -> popup.close());

            HBox btnBox = new HBox(20, yesBtn, noBtn);
            btnBox.setAlignment(Pos.CENTER);

            VBox popupVBox = new VBox(20, question, btnBox);
            popupVBox.setAlignment(Pos.CENTER);
            popupVBox.setPadding(new Insets(15));
            popupVBox.setStyle("-fx-background-color: white; -fx-border-color: black; -fx-border-width: 1px;");

            Scene popupScene = new Scene(popupVBox, 300, 150);
            popup.setScene(popupScene);
            popup.showAndWait();
        });


    }
    public BorderPane getroot(){
        return root;
    }
}
