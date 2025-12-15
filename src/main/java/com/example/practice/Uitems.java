package com.example.practice;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Uitems  {
    Main main;
    BorderPane root;
    public Uitems(Main main){
        this.main=main;
        createview();
    }
public void createview(){
        root = new BorderPane();
        root.setStyle("-fx-background-color: black;");

        // ===== TOP: Heading =====
        Label heading = new Label("Upload Item");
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

        // Labels and Inputs
        Label categoryLabel = new Label("Category:");
        categoryLabel.setStyle("-fx-text-fill: white;");
        ComboBox<String> categoryBox = new ComboBox<>();
        categoryBox.getItems().addAll("Books", "Electronics", "Stationery");
        categoryBox.setPrefWidth(200);

        Label gradeLabel = new Label("Grade:");
        gradeLabel.setStyle("-fx-text-fill: white;");
        ComboBox<String> gradeBox = new ComboBox<>();
        gradeBox.getItems().addAll("A", "B", "C");
        gradeBox.setPrefWidth(200);

        Label titleLabel = new Label("Title:");
        titleLabel.setStyle("-fx-text-fill: white;");
        TextField titleField = new TextField();

        Label subjectLabel = new Label("Subject:");
        subjectLabel.setStyle("-fx-text-fill: white;");
        TextField subjectField = new TextField();

        Label priceLabel = new Label("Price:");
        priceLabel.setStyle("-fx-text-fill: white;");
        TextField priceField = new TextField();

        Label marketPriceLabel = new Label("Market Price:");
        marketPriceLabel.setStyle("-fx-text-fill: white;");
        TextField marketPriceField = new TextField();

        // Add to grid
        grid.add(categoryLabel, 0, 0);
        grid.add(categoryBox, 1, 0);
        grid.add(gradeLabel, 0, 1);
        grid.add(gradeBox, 1, 1);
        grid.add(titleLabel, 0, 2);
        grid.add(titleField, 1, 2);
        grid.add(subjectLabel, 0, 3);
        grid.add(subjectField, 1, 3);
        grid.add(priceLabel, 0, 4);
        grid.add(priceField, 1, 4);
        grid.add(marketPriceLabel, 0, 5);
        grid.add(marketPriceField, 1, 5);

        root.setCenter(grid);

        // ===== BOTTOM: Upload Button =====
        Button uploadBtn = new Button("Upload");
        uploadBtn.setStyle("-fx-background-color: teal; -fx-text-fill: black;");
        uploadBtn.setPrefSize(100, 35);

        HBox bottomBox = new HBox(uploadBtn);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setPadding(new Insets(15,0,15,0));
        root.setBottom(bottomBox);

        // ===== Upload Action: Popup =====
        uploadBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Upload");
            alert.setHeaderText(null);
            alert.setContentText("Uploaded successfully");
            alert.showAndWait();
            // Later: Link to browse screen or clear form
        });


    }
    public BorderPane getroot(){
        return root;
    }
}
