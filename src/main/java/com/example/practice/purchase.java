package com.example.practice;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class purchase  {

   Main main;
   BorderPane root;
   public purchase(Main main){
       this.main=main;
       createview();
   }
public void createview(){
        root = new BorderPane();
        root.setStyle("-fx-background-color: black;");

        // ===== TOP: Heading =====
        Label heading = new Label("Purchase Item");
        heading.setStyle("-fx-text-fill: white; -fx-font-size: 28px; -fx-font-weight: bold;");
        VBox topBox = new VBox(heading);
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(20,0,15,0));
        root.setTop(topBox);

        // ===== CENTER: Form =====
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(15);

        // Labels and TextFields
        Label nameLabel = new Label("Name:");
        nameLabel.setStyle("-fx-text-fill: white;");
        TextField nameField = new TextField();

        Label emailLabel = new Label("Email:");
        emailLabel.setStyle("-fx-text-fill: white;");
        TextField emailField = new TextField();

        Label phoneLabel = new Label("Phone:");
        phoneLabel.setStyle("-fx-text-fill: white;");
        TextField phoneField = new TextField();

        Label addressLabel = new Label("Address:");
        addressLabel.setStyle("-fx-text-fill: white;");
        TextField addressField = new TextField();

        // Credit points option
        Label creditLabel = new Label("Use Credit Points for Discount?");
        creditLabel.setStyle("-fx-text-fill: white;");
        ToggleGroup creditGroup = new ToggleGroup();
        RadioButton yesBtn = new RadioButton("Yes");
        yesBtn.setStyle("-fx-text-fill: white;");
        yesBtn.setToggleGroup(creditGroup);
        RadioButton noBtn = new RadioButton("No");
        noBtn.setStyle("-fx-text-fill: white;");
        noBtn.setToggleGroup(creditGroup);

        HBox creditBox = new HBox(20, yesBtn, noBtn);
        creditBox.setAlignment(Pos.CENTER_LEFT);

        // Discount and final price labels
        Label discountLabel = new Label("Discount Applied: $0");
        discountLabel.setStyle("-fx-text-fill: white;");
        Label finalPriceLabel = new Label("Final Price: $100");
        finalPriceLabel.setStyle("-fx-text-fill: white;");

        // Add elements to grid
        grid.add(nameLabel, 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(emailLabel, 0, 1);
        grid.add(emailField, 1, 1);
        grid.add(phoneLabel, 0, 2);
        grid.add(phoneField, 1, 2);
        grid.add(addressLabel, 0, 3);
        grid.add(addressField, 1, 3);
        grid.add(creditLabel, 0, 4);
        grid.add(creditBox, 1, 4);
        grid.add(discountLabel, 0, 5, 2, 1);
        grid.add(finalPriceLabel, 0, 6, 2, 1);

        // Update discount/final price when credit option changes
        yesBtn.setOnAction(e -> {
            discountLabel.setText("Discount Applied: $10");
            finalPriceLabel.setText("Final Price: $90");
        });
        noBtn.setOnAction(e -> {
            discountLabel.setText("Discount Applied: $0");
            finalPriceLabel.setText("Final Price: $100");
        });

        root.setCenter(grid);

        // ===== BOTTOM: Checkout Button =====
        Button checkoutBtn = new Button("Checkout");
        checkoutBtn.setStyle("-fx-background-color: teal; -fx-text-fill: black;");
        checkoutBtn.setPrefSize(100, 35);
        checkoutBtn.setOnAction(e -> {main.showDashboardScreen();});
        HBox bottomBox = new HBox(checkoutBtn);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setPadding(new Insets(15,0,15,0));

        // ===== Checkout Action: Show Popup =====
        checkoutBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Purchase");
            alert.setHeaderText(null);
            alert.setContentText("Item purchased successfully");
            alert.showAndWait();
            // Later: Link to browse screen here
        });

        root.setBottom(bottomBox);


    }
    public BorderPane getroot(){
       return root;
    }
}
