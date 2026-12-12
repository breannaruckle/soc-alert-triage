package com.socalerttriage;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Instant;
/**
 *
 * @author Bre
 */
public class AlertFileHandler {
    
    
    public static void loadAlerts(String fileName, AlertManager<SecurityAlert> manager)
    {
        File alertFile = new File(fileName);
        
        try (Scanner fileScanner = new Scanner(alertFile))
        {
            while (fileScanner.hasNextLine())
            {
                String line = fileScanner.nextLine();
                if (line.isBlank())
                {
                    continue;
                }
                try
                {
                    String[] fields = line.split(",");
                    if (fields.length < 3)
                    {
                        throw new IllegalArgumentException("Invalid alert record: " + line);
                    }
                    String alertType = fields[0];
                    int severity = Integer.parseInt(fields[1]);
                    int alertID = Integer.parseInt(fields[2]);


                    if (alertType.equals("AUTHENTICATION"))
                    {
                        if (fields.length != 5)
                        {
                            throw new IllegalArgumentException("Invalid authentication alert record: " + line);
                        }
                        AuthenticationAlert alert = new AuthenticationAlert(severity, alertID, fields[3], fields[4]);
                        manager.addAlert(alert);
                    }
                    else if (alertType.equals("MALWARE"))
                    {
                        if (fields.length != 6)
                        {
                            throw new IllegalArgumentException("Invalid malware alert record: " + line);
                        }
                        MalwareAlert alert = new MalwareAlert(severity, alertID, fields[3], fields[4], fields[5]);
                        manager.addAlert(alert);
                    }
                    else
                    {
                        throw new IllegalArgumentException("Unknown alert type: " + alertType);
                    }
                }
                catch (IllegalArgumentException e)
                {
                    String errorMessage = e.getMessage();
                    System.out.println("ERROR: " + errorMessage);
                }
                
            }
        }
        catch (FileNotFoundException e)
        {
            String errorMessage = e.getMessage();
            System.out.println("ERROR: " + errorMessage);
        }
    }
    
    public static boolean saveHistory(String fileName, AlertHistory actionHistory)
    {
       ArrayList<AlertAction> copiedActions = actionHistory.getActions(); 
       
       File triageHistoryFile = new File(fileName);
       
       try (FileWriter fileWriter = new FileWriter(triageHistoryFile))
       {
           fileWriter.write("AlertID,PreviousStatus,NewStatus,Timestamp\n");
           for (AlertAction currentAction : copiedActions)
           {
               int alertID = currentAction.getAlertID();
               AlertStatus previousStatus = currentAction.getPreviousStatus();
               AlertStatus newStatus = currentAction.getNewStatus();
               Instant timeStamp = currentAction.getTimestamp();
               
               String actionRecord = alertID + "," + previousStatus + "," + newStatus + "," + timeStamp + "\n";
               fileWriter.write(actionRecord);
           }
       }
       catch (IOException e)
       {
           String errorMessage = e.getMessage();
           System.out.println("ERROR: " + errorMessage);
           return false;
       }
       return true;
    }
    
    
    
    

}
