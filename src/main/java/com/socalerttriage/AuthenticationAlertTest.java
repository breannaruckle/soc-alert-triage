package com.socalerttriage;

/**
 *
 * @author Bre
 */
public class AuthenticationAlertTest {

    public static void main(String[] args) {
        AuthenticationAlert authAlert1 = new AuthenticationAlert(2, 1002, "adminqw", "192.6.2.20");
        AuthenticationAlert authAlert2 = new AuthenticationAlert(1, 1005, "adminwq", "192.0.2.15");
        System.out.println("Severity level: " + authAlert2.getSeverity() + " | Alert ID: " + authAlert2.getAlertID() + " | Username: " + authAlert2.getUsername() + " | Source IP: " + authAlert2.getSourceIP());
        System.out.println("Severity level: " + authAlert1.getSeverity() + " | Alert ID: " + authAlert1.getAlertID() + " | Username: " + authAlert1.getUsername() + " | Source IP: " + authAlert1.getSourceIP());
        try {
            AuthenticationAlert authAlert10 = new AuthenticationAlert(2, 1003, "admin2", "");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            AuthenticationAlert authAlert3 = new AuthenticationAlert(2, 1003, "", "192.0.2.20");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Severity level: " + authAlert2.getSeverity());

        AuthenticationAlert authAlert7 = new AuthenticationAlert(3, 1004, "admin", "192.0.2.15");
        System.out.println("Severity level: " + authAlert7.getSeverity() + " | Alert ID: " + authAlert7.getAlertID() + " | Username: " + authAlert7.getUsername() + " | Source IP: " + authAlert7.getSourceIP());

    }
}
