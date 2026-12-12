package com.socalerttriage;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.event.EventHandler;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.layout.HBox;
/**
 *
 * @author Bre
 */
public class SOCAlertTriage extends Application {

    private AlertManager<SecurityAlert> manager = new AlertManager<>();
    private ListView<String> historyList;
    private ListView<String> alertList;
    private Label totalAlertsLabel;
    private Label pendingAlertsLabel;
    private Label actionCount;
    
    
    
    
    public static void main(String[] args) {
        launch(args);
    }
    
    @Override
    public void start(Stage primaryStage)
    {
        AlertFileHandler.loadAlerts("alerts.csv", manager);
        
        primaryStage.setTitle("SOC ALERT TRIAGE");
        VBox root = new VBox();
        root.setSpacing(10);
        root.setPadding(new Insets(15));
        
        Label heading = new Label("Security Operations Center");
        totalAlertsLabel = new Label("Total alerts: " + manager.getTotalAlertCount());
        pendingAlertsLabel = new Label("Pending alerts: " + manager.getPendingCount());
        actionCount = new Label("Action count: " + manager.getActionHistory().getActionCount());
        
        HBox statisticsBox = new HBox();
        statisticsBox.setSpacing(25);
        
        Label alertsHeading = new Label("Security Alerts");
        Label triageHeading = new Label("Triage Controls");
        Label historyHeading = new Label("Action History");
        
        heading.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #142438");
        alertsHeading.setStyle("-fx-font-size: 16px; -fx-font-weight: bold");
        triageHeading.setStyle("-fx-font-size: 16px; -fx-font-weight: bold");
        historyHeading.setStyle("-fx-font-size: 16px; -fx-font-weight: bold");
        root.setStyle("-fx-background-color: #EDF1F6");

        


        alertList = new ListView<>();
        historyList = new ListView<>();
        
        TextField alertIDField = new TextField();
        alertIDField.setPromptText("Enter alert ID");
        alertIDField.setMaxWidth(250);
        
        
        HBox triageButtons = new HBox();
        triageButtons.setSpacing(10);
        Button acknowledgeButton = new Button("Acknowledge");
        Button escalateButton = new Button("Escalate");
        Button resolveButton = new Button("Resolve");
        Button dismissButton = new Button("Dismiss");
        Button exportButton = new Button("Export History");
        acknowledgeButton.setStyle("-fx-background-color: #263E59; -fx-text-fill: white");
        escalateButton.setStyle("-fx-background-color: #263E59; -fx-text-fill: white");
        resolveButton.setStyle("-fx-background-color: #263E59; -fx-text-fill: white");
        dismissButton.setStyle("-fx-background-color: #263E59; -fx-text-fill: white");
        exportButton.setStyle("-fx-background-color: #263E59; -fx-text-fill: white");
 
        
        
        Label feedbackLabel = new Label("System ready.");
        feedbackLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 13px");

        
        acknowledgeButton.setOnAction(new EventHandler<ActionEvent>()
        {
             
            @Override
            public void handle(ActionEvent event)
            {
                try
                {
                String input = alertIDField.getText();
                int alertID = Integer.parseInt(input);
                manager.acknowledgeAlert(alertID);
                refreshDisplay();
                feedbackLabel.setText("Alert successfully acknowledged.");
                }
                
                catch (IllegalArgumentException e)
                {
                    String errorMessage = e.getMessage();
                    System.out.println("ERROR: " + errorMessage);
                    feedbackLabel.setText(errorMessage);
                            
                }
                catch (IllegalStateException e)
                {
                    String errorMessage = e.getMessage();
                    System.out.println("ERROR: " + errorMessage);
                    feedbackLabel.setText(errorMessage);
                }
            }
            
            
        });
        
        
        escalateButton.setOnAction(event ->
        {
            try
                {
                String input = alertIDField.getText();
                int alertID = Integer.parseInt(input);
                manager.escalateAlert(alertID);
                refreshDisplay();
                feedbackLabel.setText("Alert successfully escalated.");
                }
                
                catch (IllegalArgumentException e)
                {
                    String errorMessage = e.getMessage();
                    System.out.println("ERROR: " + errorMessage);
                    feedbackLabel.setText(errorMessage);
                            
                }
                catch (IllegalStateException e)
                {
                    String errorMessage = e.getMessage();
                    System.out.println("ERROR: " + errorMessage);
                    feedbackLabel.setText(errorMessage);
                }
        
        
        });
        
        
        resolveButton.setOnAction(event ->
        {
            try
                {
                String input = alertIDField.getText();
                int alertID = Integer.parseInt(input);
                manager.resolveAlert(alertID);
                refreshDisplay();
                feedbackLabel.setText("Alert successfully resolved.");
                }
                
                catch (IllegalArgumentException e)
                {
                    String errorMessage = e.getMessage();
                    System.out.println("ERROR: " + errorMessage);
                    feedbackLabel.setText(errorMessage);
                            
                }
                catch (IllegalStateException e)
                {
                    String errorMessage = e.getMessage();
                    System.out.println("ERROR: " + errorMessage);
                    feedbackLabel.setText(errorMessage);
                }
        
        
        });
        
        
        dismissButton.setOnAction(event ->
        {
            try
                {
                String input = alertIDField.getText();
                int alertID = Integer.parseInt(input);
                manager.dismissAlert(alertID);
                refreshDisplay();
                feedbackLabel.setText("Alert successfully dismissed.");
                }
                
                catch (IllegalArgumentException e)
                {
                    String errorMessage = e.getMessage();
                    System.out.println("ERROR: " + errorMessage);
                    feedbackLabel.setText(errorMessage);
                            
                }
                catch (IllegalStateException e)
                {
                    String errorMessage = e.getMessage();
                    System.out.println("ERROR: " + errorMessage);
                    feedbackLabel.setText(errorMessage);
                }
        
        
        });
        
        exportButton.setOnAction(event ->
        {
           boolean exportSuccess = AlertFileHandler.saveHistory("triage_history.csv", manager.getActionHistory());
           if (exportSuccess == true)
           {
               feedbackLabel.setText("History successfully exported.");
           }
           else
           {
               feedbackLabel.setText("History export failed.");
           }
            
            
        });
        
        
        
        
        
        
        
        
        
        

        
        
        root.getChildren().add(heading);
        statisticsBox.getChildren().add(totalAlertsLabel);
        statisticsBox.getChildren().add(pendingAlertsLabel);
        statisticsBox.getChildren().add(actionCount);
        root.getChildren().add(statisticsBox);
        root.getChildren().add(alertsHeading);
        root.getChildren().add(alertList);
        root.getChildren().add(triageHeading);
        root.getChildren().add(alertIDField);
        root.getChildren().add(triageButtons);
        triageButtons.getChildren().add(acknowledgeButton);
        triageButtons.getChildren().add(escalateButton);
        triageButtons.getChildren().add(resolveButton);
        triageButtons.getChildren().add(dismissButton);
        root.getChildren().add(historyHeading);
        root.getChildren().add(historyList);
        root.getChildren().add(exportButton);
        root.getChildren().add(feedbackLabel);
        
        
        refreshDisplay();
        
        Scene scene = new Scene(root, 1000, 700);
        
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    
    private void refreshDisplay()
    {
        alertList.getItems().clear();
        
        
        
        for (SecurityAlert currentAlert : manager.getAllAlerts())
        {
            String alertDetails = currentAlert.getAlertID() + " | " + currentAlert.getSeverity() + " | " + currentAlert.getAlertStatus() + " | " + currentAlert.getDescription();
            alertList.getItems().add(alertDetails);
        }
        
        historyList.getItems().clear();
        
        for (AlertAction currentAction : manager.getActionHistory().getActions())
        {
            String actionDetails = currentAction.getAlertID() + " | " + currentAction.getPreviousStatus() + " | " + currentAction.getNewStatus() + " | " + currentAction.getTimestamp();
            historyList.getItems().add(actionDetails);
        }
        
        totalAlertsLabel.setText("Total alerts: " + manager.getTotalAlertCount());
        pendingAlertsLabel.setText("Pending alerts: " + manager.getPendingCount());
        actionCount.setText("Action count: " + manager.getActionHistory().getActionCount());
        
        
    }
    
    
    
    
}
