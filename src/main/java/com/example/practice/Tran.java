package com.example.practice;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Tran {

    Main main;
    BorderPane root;
    public Tran(Main main){
        this.main=main;
        createview();
    }
public void createview(){
        root = new BorderPane();
        root.setStyle("-fx-background-color: black;");

        // ===== TOP: Heading =====
        Label heading = new Label("Transactions");
        heading.setStyle("-fx-text-fill: white; -fx-font-size: 28px; -fx-font-weight: bold;");
        VBox topBox = new VBox(heading);
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(20,0,15,0));
        root.setTop(topBox);

        // ===== CENTER: Scrollable Transaction List =====
        VBox transactionBox = new VBox(10);
        transactionBox.setPadding(new Insets(10));
        transactionBox.setStyle("-fx-background-color: #222;");
        transactionBox.setAlignment(Pos.TOP_LEFT);

        // Sample transactions (later replace with real data)
        Label t1 = new Label("Transaction 1: Bought Item A");
        t1.setStyle("-fx-text-fill: white; -fx-padding: 5px;");
        Label t2 = new Label("Transaction 2: Sold Item B");
        t2.setStyle("-fx-text-fill: white; -fx-padding: 5px;");
        Label t3 = new Label("Transaction 3: Bought Item C");
        t3.setStyle("-fx-text-fill: white; -fx-padding: 5px;");
        Label t4 = new Label("Transaction 4: Sold Item D");
        t4.setStyle("-fx-text-fill: white; -fx-padding: 5px;");
        Label t5 = new Label("Transaction 5: Bought Item E");
        t5.setStyle("-fx-text-fill: white; -fx-padding: 5px;");

        // Add transactions to VBox
        transactionBox.getChildren().addAll(t1, t2, t3, t4, t5);

        // ScrollPane for transactions
        ScrollPane scrollPane = new ScrollPane(transactionBox);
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
            // For now, show selected transaction in a popup
            Label selected = null;
            if (t1.isFocused()) selected = t1;
            else if (t2.isFocused()) selected = t2;
            else if (t3.isFocused()) selected = t3;
            else if (t4.isFocused()) selected = t4;
            else if (t5.isFocused()) selected = t5;

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Transaction Details");
            alert.setHeaderText(null);
            if (selected != null) {
                alert.setContentText("Details for:\n" + selected.getText());
            } else {
                alert.setContentText("Please select a transaction first!");
            }
            alert.showAndWait();
        });


    }
    public BorderPane getroot(){
        return root;
    }
}
