package com.example.practice;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    public static Stage primaryStage;
    @Override
    public void start(Stage primaryStage) throws Exception{
        this.primaryStage = primaryStage;
        showDemo();

        primaryStage.show();

    }
public void showDemo(){
    Demo welcomeScreen = new Demo(this);
    Scene scene = new Scene(welcomeScreen.getroot(), 800, 500);
    primaryStage.setScene(scene);
}
public void showLoginScreen(){
        Demo1 Login  = new Demo1(this);
        Scene scene=new Scene(Login.getroot(),800,500);
        primaryStage.setScene(scene);
}
public void showRegisterScreen(){
        Demo2 Register  = new Demo2(this);
        Scene scene=new Scene(Register.getroot(),800,500);
        primaryStage.setScene(scene);
}
public void showDashboardScreen(){
        Dash Dashboard  = new Dash(this);
        Scene scene=new Scene(Dashboard.getroot(),800,500);
        primaryStage.setScene(scene);
}
public void showProfileScreen(){
        Prof Profile  = new Prof(this);
        Scene scene=new Scene(Profile.getroot(),800,500);
        primaryStage.setScene(scene);
}
public void showBrowse(){
        Bitems Browse  = new Bitems(this);
        Scene scene=new Scene(Browse.getroot(),800,500);
        primaryStage.setScene(scene);
}
public void showUploadedItems(){
        Uitems Uploaded  = new Uitems(this);
        Scene scene=new Scene(Uploaded.getroot(),800,500);
        primaryStage.setScene(scene);
}
public void showMyUploads(){
        MUitems MyUploads  = new MUitems(this);
        Scene scene=new Scene(MyUploads.getroot(),800,500);
        primaryStage.setScene(scene);
}
public void showTransactions(){
        Tran transactions  = new Tran(this);
        Scene scene=new Scene(transactions.getroot(),800,500);
        primaryStage.setScene(scene);
}
public void showUpdateProfile(){
        updateprof update  = new updateprof(this);
        Scene scene=new Scene(update.getroot(),800,500);
        primaryStage.setScene(scene);
}
public void showPurchase(){
        purchase purchase  = new purchase(this);
        Scene scene=new Scene(purchase.getroot(),800,500);
        primaryStage.setScene(scene);
}
public void showForgotPassword(){
        Forgot forgot  = new Forgot(this);
        Scene scene=new Scene(forgot.getroot(),800,500);
        primaryStage.setScene(scene);
}

    public static void main(String[] args) {
        launch(args);
    }
}
