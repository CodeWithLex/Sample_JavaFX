/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package samplefx;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.animation.ScaleTransition;
import javafx.animation.RotateTransition;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * FXML Controller class
 *
 * @author User
 */
public class DashboardController implements Initializable {

    /**
     * Initializes the controller class.
     */
  @FXML
private Button sampleBtn;

@FXML
private HBox titleBar;

@FXML
private Label titleLabel;

@FXML
private Button minimizeBtn;

@FXML
private Button maximizeBtn;

@FXML
private Button closeBtn;

private double xOffset = 0;
private double yOffset = 0;
private boolean isMaximized = false;

@FXML
private void samplePush() {
    System.out.println("Borrow clicked");
    
    // Create scale animation
    ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(200), sampleBtn);
    scaleTransition.setFromX(1.0);
    scaleTransition.setFromY(1.0);
    scaleTransition.setToX(1.2);
    scaleTransition.setToY(1.2);
    scaleTransition.setCycleCount(2);
    scaleTransition.setAutoReverse(true);
    
    // Create rotation animation
    RotateTransition rotateTransition = new RotateTransition(Duration.millis(200), sampleBtn);
    rotateTransition.setByAngle(10);
    rotateTransition.setCycleCount(4);
    rotateTransition.setAutoReverse(true);
    
    // Play animations
    scaleTransition.play();
    rotateTransition.play();
}   

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Controller initialized successfully
        
        // Make title bar draggable
        titleBar.setOnMousePressed(event -> {
            xOffset = event.getSceneX();
            yOffset = event.getSceneY();
        });
        
        titleBar.setOnMouseDragged(event -> {
            Stage stage = (Stage) titleBar.getScene().getWindow();
            stage.setX(event.getScreenX() - xOffset);
            stage.setY(event.getScreenY() - yOffset);
        });
    }
    
    @FXML
    private void handleMinimize() {
        Stage stage = (Stage) minimizeBtn.getScene().getWindow();
        stage.setIconified(true);
    }
    
    @FXML
    private void handleMaximize() {
        Stage stage = (Stage) maximizeBtn.getScene().getWindow();
        if (isMaximized) {
            stage.setMaximized(false);
            isMaximized = false;
        } else {
            stage.setMaximized(true);
            isMaximized = true;
        }
    }
    
    @FXML
    private void handleClose() {
        Platform.exit();
    }
    
}
