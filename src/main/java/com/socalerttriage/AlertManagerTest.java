package com.socalerttriage;

/**
 *
 * @author Bre
 */
public class AlertManagerTest {
    public static void main(String[] args) {
        
        AlertManager<SecurityAlert> manager = new AlertManager<>();
        SecurityAlert authAlert1 = new AuthenticationAlert(4, 1001, "admin", "192.1.0.24");
        SecurityAlert malAlert1 = new MalwareAlert(2, 1002, "CHAH", "WORKSTATION-01", "C://Windows>");
        manager.addAlert(authAlert1);
        manager.addAlert(malAlert1);
        
        System.out.println("Pending alert count: " + manager.getPendingCount());
        System.out.println("Has pending alerts: " + manager.hasPendingAlerts());
        
        System.out.println("Next alert ID: " + manager.peekNextAlert().getAlertID());
        System.out.println("Pending alert count: " + manager.getPendingCount());
        
        System.out.println("Retrieved alert ID: " + manager.getNextAlert().getAlertID());
        System.out.println("Pending alert count: " + manager.getPendingCount());
        System.out.println("Next alert ID: " + manager.peekNextAlert().getAlertID());
        
        System.out.println("Retrieved alert ID: " + manager.getNextAlert().getAlertID());
        System.out.println("Pending alert count: " + manager.getPendingCount());
        System.out.println("Has pending alerts: " + manager.hasPendingAlerts());
        System.out.println("Peek empty queue: " + manager.peekNextAlert());
        System.out.println("Retrieve from empty queue: " + manager.getNextAlert());
        
        try 
        {
            manager.addAlert(null);
        } 
        catch (IllegalArgumentException e)
        {
            String errorMessage = e.getMessage();
            System.out.println("ERROR: " + errorMessage);
        }
        System.out.println("Pending alert count: " + manager.getPendingCount());
        
        authAlert1.acknowledge();
        try
        {
           manager.addAlert(authAlert1); 
        } 
        catch (IllegalStateException e)
        {
            String errorMessage = e.getMessage();
            System.out.println("ERROR: " + errorMessage);
        }
        System.out.println("Pending alert count: " + manager.getPendingCount());
        
        
        
        AlertManager<AuthenticationAlert> authManager = new AlertManager<>();
        AlertManager<MalwareAlert> malwareManager = new AlertManager<>();
        
        AuthenticationAlert authAlert3 = new AuthenticationAlert(2, 1003, "admin", "192.2.65.82");
        MalwareAlert malAlert4 = new MalwareAlert(3, 1004, "CAH", "WORKSTATION-125", "C://Windows");
                
        authManager.addAlert(authAlert3);
        malwareManager.addAlert(malAlert4);
        
        
        AlertReport.printPendingSummary(authManager);
        AlertReport.printPendingSummary(malwareManager);
        AlertReport.printPendingSummary(manager);
        
        AuthenticationAlert duplicateAlert = new AuthenticationAlert(2, 1001, "admin", "192.1.5.76");
        
        try
        {
            manager.addAlert(duplicateAlert);
        }
        catch (IllegalArgumentException e)
        {
            String errorMessage = e.getMessage();
            System.out.println("ERROR: " + errorMessage);
        }
        System.out.println("Pending alert count: " + manager.getPendingCount());
        
        AuthenticationAlert duplicatePendingAlert = new AuthenticationAlert(1, 1003, "admin", "192.44.2.1");
        
        try
        {
            authManager.addAlert(duplicatePendingAlert);
        }
        catch (IllegalArgumentException e)
        {
            String errorMessage = e.getMessage();
            System.out.println("ERROR: " + errorMessage);
        }
        System.out.println("Pending alert count: " + authManager.getPendingCount());
        
        System.out.println("Pending alert count: " + manager.getPendingCount());
        System.out.println("Total alert count: " + manager.getTotalAlertCount());
        
        System.out.println("Found alert ID: " + manager.findAlertByID(1001).getAlertID());
        System.out.println("Found alert status: " + manager.findAlertByID(1001).getAlertStatus());
        System.out.println("Search for alert 9999: " + manager.findAlertByID(9999));
     
        
        AlertManager<SecurityAlert> triageManager = new AlertManager<>();
        SecurityAlert alert5 = new SecurityAlert(1, 1006);
        SecurityAlert alert6 = new SecurityAlert(2, 1007);
        triageManager.addAlert(alert5);
        triageManager.addAlert(alert6);
        
        triageManager.acknowledgeAlert(1007);
        
        System.out.println("Pending alert count: " + triageManager.getPendingCount());
        System.out.println("Total alert count: " + triageManager.getTotalAlertCount());
        System.out.println("Action history count: " + triageManager.getActionHistory().getActionCount());
        System.out.println("Next pending alert ID: " + triageManager.peekNextAlert().getAlertID());
        System.out.println("Alert 1007's status: " + triageManager.findAlertByID(1007).getAlertStatus());
        System.out.println("Latest action's previous status: " + triageManager.getActionHistory().getLatestAction().getPreviousStatus());
        System.out.println("Latest actions new status: " + triageManager.getActionHistory().getLatestAction().getNewStatus());
        
        triageManager.escalateAlert(1007);
        triageManager.resolveAlert(1007);
        triageManager.acknowledgeAlert(1006);
        triageManager.dismissAlert(1006);
        
        System.out.println("Pending alert count: " + triageManager.getPendingCount());
        System.out.println("Total alert count: " + triageManager.getTotalAlertCount());
        System.out.println("Action history count: " + triageManager.getActionHistory().getActionCount());
        System.out.println("Alert 1007's status: " + triageManager.findAlertByID(1007).getAlertStatus());
        System.out.println("Alert 1006's status: " + triageManager.findAlertByID(1006).getAlertStatus());
        System.out.println("Latest action's alert ID: " + triageManager.getActionHistory().getLatestAction().getAlertID());
        System.out.println("Latest action's previous status: " + triageManager.getActionHistory().getLatestAction().getPreviousStatus());
        System.out.println("Latest action's new status: " + triageManager.getActionHistory().getLatestAction().getNewStatus());
        
        try
        {
            triageManager.escalateAlert(9999);
        }
        catch (IllegalArgumentException e)
        {
            String errorMessage = e.getMessage();
            System.out.println("ERROR: " + errorMessage);
        }
        
        try
        {
            triageManager.resolveAlert(1007);
        }
        catch (IllegalStateException e)
        {
            String errorMessage = e.getMessage();
            System.out.println("ERROR: " + errorMessage);
        }
        
        System.out.println("Action history count: " + triageManager.getActionHistory().getActionCount());
        System.out.println("Pending alert count: " + triageManager.getPendingCount());
        
        System.out.println("Alerts: " + triageManager.countAlertsBySeverity(1));
        System.out.println("Alerts: " + triageManager.countAlertsBySeverity(2));
        System.out.println("Alerts: " + triageManager.countAlertsBySeverity(3));
        System.out.println("Alerts: " + triageManager.countAlertsBySeverity(4));
        
        
        try
        {
            System.out.println("Alerts: " + triageManager.countAlertsBySeverity(5)); 
        }
        catch (IllegalArgumentException e)
        {
            String errorMessage = e.getMessage();
            System.out.println("ERROR: " + errorMessage);
        }
        
        
        try
        {
        System.out.println("Alerts: " + triageManager.countAlertsBySeverity(6));
        }
        catch (IllegalArgumentException e)
        {
            String errorMessage = e.getMessage();
            System.out.println("ERROR: " + errorMessage);
        }
        
        
        
        AlertManager<SecurityAlert> emptyManager = new AlertManager<>();
        System.out.println("Alerts: " + emptyManager.countAlertsBySeverity(2));
    }
    
}
