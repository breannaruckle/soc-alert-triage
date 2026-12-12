package com.socalerttriage;
/**
 *
 * @author Bre
 */
public class AlertFileHandlerTest {
    public static void main(String[] args) {
        
      
        AlertManager<SecurityAlert> manager = new AlertManager<>();
        
        AlertFileHandler.loadAlerts("alerts.csv", manager);
        
        
        System.out.println("Total alert count: " + manager.getTotalAlertCount());
        System.out.println("Pending alert count: " + manager.getPendingCount());
        System.out.println("Next pending alert ID: " + manager.peekNextAlert().getAlertID());
        
        AlertFileHandler.loadAlerts("nonexistent.csv", manager);
        System.out.println("Total alert count " + manager.getTotalAlertCount());
        
        manager.acknowledgeAlert(2001);
        manager.escalateAlert(2001);
        manager.acknowledgeAlert(2002);
        
        AlertFileHandler.saveHistory("triage_history.csv", manager.getActionHistory());
        
        
        
        
        System.out.println("Action count: " + manager.getActionHistory().getActionCount());
        AlertFileHandler.saveHistory("nonexistent_folder/triage_history.csv", manager.getActionHistory());
        
    }
    
}
