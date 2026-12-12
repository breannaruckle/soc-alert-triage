package com.socalerttriage;

/**
 *
 * @author Bre
 */
public class SecurityAlertTest {

    public static void main(String[] args) {
        
        SecurityAlert authAlert1 = new AuthenticationAlert(3, 1002, "admin", "192.0.0.12");
        authAlert1.acknowledge();
        System.out.println(authAlert1.getAlertStatus());
        authAlert1.escalate();
        System.out.println(authAlert1.getAlertStatus());
        authAlert1.resolve();
        System.out.println(authAlert1.getAlertStatus());
        
        
        try
        {
            authAlert1.dismiss();
        }
        catch (IllegalStateException e)
        {
            String errorMessage = e.getMessage();
            System.out.println("ERROR: " + errorMessage);
        }
        System.out.println(authAlert1.getAlertStatus());       
        
        SecurityAlert authAlert2 = new AuthenticationAlert(2, 1003, "second", "192.0.2.14");
        SecurityAlert malAlert1 = new MalwareAlert(1, 1004, "HGA", "WORKSTATION-014", "C://User:/admin/Documents/Suspicious");
        
        authAlert2.acknowledge();
        System.out.println(authAlert2.getAlertStatus());
        authAlert2.resolve();
        System.out.println(authAlert2.getAlertStatus());
        
        malAlert1.acknowledge();
        System.out.println(malAlert1.getAlertStatus());
        malAlert1.dismiss();
        System.out.println(malAlert1.getAlertStatus());
        
        SecurityAlert malAlert2 = new MalwareAlert(1, 1005, "GAOJ", "WORKSTATION-29", "C://ProgramFiles/book");
        
        malAlert2.acknowledge();
        System.out.println(malAlert2.getAlertStatus());
        malAlert2.escalate();
        System.out.println(malAlert2.getAlertStatus());
        malAlert2.dismiss();
        System.out.println(malAlert2.getAlertStatus());
        
        
        try
        {
            malAlert2.escalate();
        }
        catch (IllegalStateException e)
        {
            String errorMessage = e.getMessage();
            System.out.println("ERROR: " + errorMessage);
        }
        System.out.println(malAlert2.getAlertStatus());
        
        
        SecurityAlert authAlert3 = new AuthenticationAlert(2, 1006, "admin", "192.1.7.24");
        
        try
        {
            authAlert3.escalate(); 
        }
        catch (IllegalStateException e)
        {
            String errorMessage = e.getMessage();
            System.out.println("ERROR: " + errorMessage);
        }    
        System.out.println(authAlert3.getAlertStatus());
        
        
        authAlert3.acknowledge();
        try
        {
            authAlert3.acknowledge();
        }
        catch (IllegalStateException e)
        {
            String errorMessage = e.getMessage();
            System.out.println("ERROR: " + errorMessage);
        }
        System.out.println(authAlert3.getAlertStatus());
        
        
    }

}

