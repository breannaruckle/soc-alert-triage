package com.socalerttriage;

/**
 *
 * @author Bre
 */
public class AlertActionTest {
    public static void main(String[] args)
    {
        AlertAction alertAction1 = new AlertAction(1001, AlertStatus.PENDING, AlertStatus.ACKNOWLEDGED);
        
        
        System.out.println("Alert ID: " + alertAction1.getAlertID());
        System.out.println("Previous status: " + alertAction1.getPreviousStatus());
        System.out.println("New status: " + alertAction1.getNewStatus());
        System.out.println("Timestamp: " + alertAction1.getTimestamp());
        
        
        try
        {
            AlertAction alertAction2 = new AlertAction(-1, AlertStatus.PENDING, AlertStatus.ACKNOWLEDGED);
        }
        catch (IllegalArgumentException e)
        {
            String errorMessage = e.getMessage();
            System.out.println("ERROR: " + errorMessage);
        }
        
        try
        {
            AlertAction alertAction3 = new AlertAction(1001, null, AlertStatus.ACKNOWLEDGED);
        }
        catch (IllegalArgumentException e)
        {
            String errorMessage = e.getMessage();
            System.out.println("ERROR: " + errorMessage);
        }
        
        try
        {
            AlertAction alertAction4 = new AlertAction(1001, AlertStatus.PENDING, null);
        }
        catch (IllegalArgumentException e)
        {
            String errorMessage = e.getMessage();
            System.out.println("ERROR: " + errorMessage);
        }
        
        
        try
        {
            AlertAction alertAction5 = new AlertAction(1001, AlertStatus.PENDING, AlertStatus.PENDING);
        }
        catch (IllegalArgumentException e)
        {
            String errorMessage = e.getMessage();
            System.out.println("ERROR: " + errorMessage);
        }
        
    }
    
    
    
    
    
    
}
