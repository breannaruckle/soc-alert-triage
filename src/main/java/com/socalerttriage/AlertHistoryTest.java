package com.socalerttriage;
import java.util.ArrayList;

/**
 *
 * @author Bre
 */
public class AlertHistoryTest {
    public static void main(String[] args) {
    
        
        AlertHistory history = new AlertHistory();
        
        AlertAction action1 = new AlertAction(1001, AlertStatus.PENDING, AlertStatus.ACKNOWLEDGED);
        AlertAction action2 = new AlertAction(1002, AlertStatus.PENDING, AlertStatus.ACKNOWLEDGED);
        AlertAction action3 = new AlertAction(1001, AlertStatus.ACKNOWLEDGED, AlertStatus.ESCALATED);
        
        history.recordAction(action1);
        history.recordAction(action2);
        history.recordAction(action3);
        
        
        System.out.println();
        
        ArrayList<AlertAction> copiedActions = history.getActions();
        System.out.println("Number of elements: " + copiedActions.size());
        copiedActions.remove(0);
        System.out.println("Number of elements: " + copiedActions.size());
        
        
        System.out.println();
        
        
        
        
        
        
        
        System.out.println("Action count: " + history.getActionCount());
        System.out.println("Has actions: " + history.hasActions());
        
        
        System.out.println("Latest action alertID: " + history.getLatestAction().getAlertID());
        System.out.println("Latest action new status: " + history.getLatestAction().getNewStatus());
        System.out.println("Action count: " + history.getActionCount());
        
        AlertAction removedAction = history.removeLatestAction();
        

        System.out.println("Removed action alert ID: " + removedAction.getAlertID());
        System.out.println("Removed action new status: " + removedAction.getNewStatus());
        System.out.println("Action count: " + history.getActionCount());
        System.out.println("Latest action alert ID: " + history.getLatestAction().getAlertID());
        
        System.out.println("Removed action alert ID: " + history.removeLatestAction().getAlertID());
        System.out.println("Removed action alert ID: " + history.removeLatestAction().getAlertID());
        System.out.println("Action count: " +  history.getActionCount());
        System.out.println("Has action: " + history.hasActions());
        System.out.println("Peek empty stack: " + history.getLatestAction());
        System.out.println("Pop empty stack: " + history.removeLatestAction());
        
        try
        {
            history.recordAction(null);
        }
        catch (IllegalArgumentException e)
        {
            String errorMessage = e.getMessage();
            System.out.println("ERROR: " + errorMessage);
        }
        
        System.out.println("Action count: " + history.getActionCount());
    }
    
}
