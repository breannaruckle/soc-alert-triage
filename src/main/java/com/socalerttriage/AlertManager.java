package com.socalerttriage;
import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;

/**
 *
 * @author Bre
 */
public class AlertManager<T extends SecurityAlert> implements AlertRepository<T> 
{
   
    
    private Queue<T> pendingAlerts = new LinkedList<>();
    private LinkedList<T> allAlerts = new LinkedList<>();
    private AlertHistory actionHistory = new AlertHistory();
    
    @Override
    public void addAlert(T alert)
    {
        if (alert == null)
        {
            throw new IllegalArgumentException("Alert cannot be null.");
        }
        if(alert.getAlertStatus() != AlertStatus.PENDING)
        {
            throw new IllegalStateException("Only pending alerts can be added to the queue.");
        }
        
        for (T existingAlert : allAlerts)
        {
          if (existingAlert.getAlertID() == alert.getAlertID())
          {
              throw new IllegalArgumentException("An alert with this ID already exists.");
          }
        }
        
        
        
        pendingAlerts.offer(alert);
        allAlerts.add(alert);
    }
    
    @Override
    public T getNextAlert()
    {
        return pendingAlerts.poll();
    }
    
    @Override
    public T peekNextAlert()
    {
        return pendingAlerts.peek();
    }
    
    @Override
    public int getPendingCount()
    {
       return pendingAlerts.size(); 
    }
    
    @Override
    public boolean hasPendingAlerts()
    {
        return !pendingAlerts.isEmpty();
    }
    
    public T findAlertByID(int alertID)
    {
        for (T currentAlert : allAlerts)
        {
            if (currentAlert.getAlertID() == alertID)
            {
                return currentAlert;
            }
        }
        return null;
    }
    
    
    public int getTotalAlertCount()
    {
        return allAlerts.size();
    }
    
    
    public void acknowledgeAlert(int alertID)
    {
        T currentAlert = findAlertByID(alertID);
        
        if (currentAlert == null)
        {
            throw new IllegalArgumentException("No alert found with ID: " + alertID);
        }
        AlertStatus previousStatus = currentAlert.getAlertStatus();
        currentAlert.acknowledge();
        AlertStatus newStatus = currentAlert.getAlertStatus();
        
        AlertAction action = new AlertAction(alertID, previousStatus, newStatus);
        actionHistory.recordAction(action);
        pendingAlerts.remove(currentAlert);
    }
    
    
    public AlertHistory getActionHistory()
    {
        return actionHistory;
    }
    
    public void escalateAlert(int alertID)
    {
        T currentAlert = findAlertByID(alertID);
        
        if (currentAlert == null)
        {
            throw new IllegalArgumentException("No alert found with ID: " + alertID);
        }
        AlertStatus previousStatus = currentAlert.getAlertStatus();
        currentAlert.escalate();
        AlertStatus newStatus = currentAlert.getAlertStatus();
        
        AlertAction action = new AlertAction(alertID, previousStatus, newStatus);
        actionHistory.recordAction(action);
    }
    
    public void resolveAlert(int alertID)
    {
        T currentAlert = findAlertByID(alertID);
        
        if (currentAlert == null)
        {
            throw new IllegalArgumentException("No alert found with ID: " + alertID);
        }
        AlertStatus previousStatus = currentAlert.getAlertStatus();
        currentAlert.resolve();
        AlertStatus newStatus = currentAlert.getAlertStatus();
        
        AlertAction action = new AlertAction(alertID, previousStatus, newStatus);
        actionHistory.recordAction(action);
        
    }
    
    public void dismissAlert(int alertID)
    {
        T currentAlert = findAlertByID(alertID);
        
        if (currentAlert == null)
        {
            throw new IllegalArgumentException("No alert found with ID: " + alertID);
        }
        AlertStatus previousStatus = currentAlert.getAlertStatus();
        currentAlert.dismiss();
        AlertStatus newStatus = currentAlert.getAlertStatus();
        
        AlertAction action = new AlertAction(alertID, previousStatus, newStatus);
        actionHistory.recordAction(action);
    }
    
    private int countAlertsBySeverity(int targetSeverity, int index)
    {
        if (index >= allAlerts.size())
        {
            return 0;
        }
        
        if (allAlerts.get(index).getSeverity() == targetSeverity)
        {
            return 1 + countAlertsBySeverity(targetSeverity, index + 1);
        }
        return countAlertsBySeverity(targetSeverity, index + 1);
    }
    
    public int countAlertsBySeverity(int targetSeverity)
    {
        if (targetSeverity < 1 || targetSeverity > 4)
        {
            throw new IllegalArgumentException("Severity must be between 1 and 4.");
        }
        return countAlertsBySeverity(targetSeverity, 0);
    }
    
    
        
    public LinkedList<T> getAllAlerts()
    {
        LinkedList<T> alertsCopy = new LinkedList<>(allAlerts);
        return alertsCopy;
    }
    
    
    
    
    
    
    
    
}
