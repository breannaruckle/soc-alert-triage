package com.socalerttriage;

/**
 *
 * @author Bre
 */
public class AuthenticationAlert extends SecurityAlert {

    private String username;
    private String sourceIP;

    public AuthenticationAlert(int severity, int alertID, String username, String sourceIP) {
        super(severity, alertID);
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be null or blank.");
        }
        this.username = username;
        if (sourceIP == null || sourceIP.isBlank()) {
            throw new IllegalArgumentException("Source IP cannot be null or blank.");
        }
        this.sourceIP = sourceIP;
    }

    public String getUsername() {
        return username;
    }

    public String getSourceIP() {
        return sourceIP;
    }
    
    @Override
    public String getDescription()
    {
        return "Authentication alert: User " + username + " from IP " + sourceIP;
    }
}
