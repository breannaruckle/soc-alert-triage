package com.socalerttriage;
import java.util.Stack;
import java.util.ArrayList;
/**
 *
 * @author Bre
 */
public class AlertHistory {
    
    private Stack<AlertAction> actionHistory = new Stack<>();
    
    public void recordAction(AlertAction action)
    {
        if (action == null)
        {
            throw new IllegalArgumentException("Action cannot be null.");
        }
        actionHistory.push(action);
    }
    
    
    public AlertAction getLatestAction()
    {
        if (actionHistory.isEmpty())
        {
            return null;
        }
        return actionHistory.peek();
    }
    
    
    public AlertAction removeLatestAction()
    {
        if (actionHistory.isEmpty())
        {
            return null;
        }
        return actionHistory.pop();
    }
    
    public int getActionCount()
    {
        return actionHistory.size();
    }
    
    public boolean hasActions()
    {
        return !actionHistory.isEmpty();
    }
    
    
    public ArrayList<AlertAction> getActions()
    {
        ArrayList<AlertAction> actionsCopy = new ArrayList<>(actionHistory);
        return actionsCopy;
    }
    
    
    
    
    
    
}
