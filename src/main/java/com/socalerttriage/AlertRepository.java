package com.socalerttriage;

/**
 *
 * @author Bre
 */
public interface AlertRepository<T extends SecurityAlert> {
    
    public void addAlert(T alert);
    public T getNextAlert();
    public T peekNextAlert();
    public int getPendingCount();
    public boolean hasPendingAlerts();
    
    
    
    
    
}
