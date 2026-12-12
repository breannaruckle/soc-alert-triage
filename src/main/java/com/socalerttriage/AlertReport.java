package com.socalerttriage;

/**
 *
 * @author Bre
 */
public class AlertReport {
    
    public static void printPendingSummary(AlertRepository<? extends SecurityAlert> manager)
    {
        System.out.println("Pending alert count: " + manager.getPendingCount());
        System.out.println("Has pending alerts: " + manager.hasPendingAlerts());
    }
    
    
    
}
