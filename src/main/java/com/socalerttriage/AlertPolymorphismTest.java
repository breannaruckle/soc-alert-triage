package com.socalerttriage;

/**
 *
 * @author Bre
 */
public class AlertPolymorphismTest {
    public static void main(String[] args)
    {

        Triagable[] triageAlerts = new Triagable[2];
        triageAlerts[0] = new AuthenticationAlert(2, 1001, "admin", "192.0.0.12");
        triageAlerts[1] = new MalwareAlert(1, 1002, "CNBAR", "WORKSTATION-012", "C://ProgramFiles/Sus");
        
        for (int i = 0; i < triageAlerts.length; i++)
        {
            triageAlerts[i].acknowledge();
            if (triageAlerts[i] instanceof SecurityAlert)
            {
                SecurityAlert tempAlert = (SecurityAlert) triageAlerts[i];
                System.out.println("Alert ID: " + tempAlert.getAlertID() + " | Status: " + tempAlert.getAlertStatus());
            }
        }
        
        
        
        
        
    }
}
