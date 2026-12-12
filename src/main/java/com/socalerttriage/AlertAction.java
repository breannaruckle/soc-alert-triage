package com.socalerttriage;
import java.time.Instant;

/**
 *
 * @author Bre
 */
public class AlertAction {
   
    private final int alertID;
    private final AlertStatus previousStatus;
    private final AlertStatus newStatus;
    private final Instant timestamp;
    
    
    public AlertAction(int alertID, AlertStatus previousStatus, AlertStatus newStatus)
    {
        if (alertID <= 0 || previousStatus == null || newStatus == previousStatus || newStatus == null)
        {
            throw new IllegalArgumentException("Invalid alert action details.");
        }
        this.alertID = alertID;
        this.newStatus = newStatus;
        this.previousStatus = previousStatus;
        timestamp = Instant.now();
    }
    
    public int getAlertID()
    {
        return alertID;
    }
    
    public AlertStatus getPreviousStatus()
    {
        return previousStatus;
    }
    
    public AlertStatus getNewStatus()
    {
        return newStatus;
    }
    
    public Instant getTimestamp()
    {
        return timestamp;
    }
}
