package com.socalerttriage;

/**
 *
 * @author Bre
 */
public class SecurityAlert implements Triagable {

    private int severity;
    private final int alertID;
    private AlertStatus status;

    public SecurityAlert(int severity, int alertID) {
        setSeverity(severity);
        if (alertID <= 0) {
            throw new IllegalArgumentException("Alert ID must be positive integer.");
        }
        this.alertID = alertID;
        this.status = AlertStatus.PENDING;
    }

    public int getSeverity() {
        return severity;
    }

    public int getAlertID() {
        return alertID;
    }
    
    public AlertStatus getAlertStatus()
    {
        return status;
    }

    public final void setSeverity(int severity) {
        if (severity < 1 || severity > 4) {
            throw new IllegalArgumentException("Severity must be between 1 and 4");
        }
        this.severity = severity;
    }
    
    public String getDescription()
    {
        return "Generic security alert";
    }
    
    @Override
    public void acknowledge()
    {
        if (status != AlertStatus.PENDING)
        {
            throw new IllegalStateException("Cannot acknowledge an alert unless its status is PENDING.");
        }
        this.status = AlertStatus.ACKNOWLEDGED;
    }
    
    @Override
    public void escalate()
    {
        if (status != AlertStatus.ACKNOWLEDGED)
        {
            throw new IllegalStateException("Cannot escalate an alert unless its status is ACKNOWLEDGED.");
        }
        this.status = AlertStatus.ESCALATED;
    }
    
    @Override
    public void resolve()
    {
        if (status != AlertStatus.ESCALATED && status != AlertStatus.ACKNOWLEDGED)
        {
            throw new IllegalStateException("Cannot resolve an alert unless its status is ACKNOWLEDGED or ESCALATED.");
        }
        this.status = AlertStatus.RESOLVED;
    }
    
    @Override
    public void dismiss()
    {
        if (status != AlertStatus.ESCALATED && status != AlertStatus.ACKNOWLEDGED)
        {
            throw new IllegalStateException("Cannot dismiss an alert unless its status is ACKNOWLEDGED or ESCALATED.");
        }
        this.status = AlertStatus.DISMISSED;
    }
}
