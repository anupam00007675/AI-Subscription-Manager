package Coursework;
import java.util.ArrayList;

/**
 * Write a description of class ProPlan here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ProPlan extends AIModel
{
    private int teamSlots;
    private ArrayList<String> teamMembers;

    public ProPlan(String modelName, double price, int parameterCount, int contextWindow, int teamSlots)
    {
        super(modelName, price, parameterCount, contextWindow);
        this.teamSlots = teamSlots;
        this.teamMembers = new ArrayList<String>();
    }

    public int getTeamSlots()
    {
        return teamSlots;
    }

    public String addTeamMember(String memberName)
    {
        if (teamSlots > 0)
        {
            teamMembers.add(memberName);
            teamSlots = teamSlots - 1;
            return "Success: " + memberName + " has been added to the team. Remaining slots: " + teamSlots;
        }
        else
        {
            return "Error: No team slots available. Please upgrade your plan.";
        }
    }

    public String removeTeamMember(String memberName)
    {
        if (teamMembers.contains(memberName))
        {
            teamMembers.remove(memberName);
            teamSlots = teamSlots + 1;
            return "Success: " + memberName + " has been removed from the team. Available slots: " + teamSlots;
        }
        else
        {
            return "Error: Team member '" + memberName + "' not found.";
        }
    }

    public String enterPrompt(String promptText, int expectedOutputTokens)
    {
        int totalTokens;
        try
        {
            totalTokens = calculateTotalToken(promptText, expectedOutputTokens);
        }
        catch (IllegalArgumentException e)
        {
            return "Error: " + e.getMessage();
        }
        
        return "Prompt submitted successfully (Pro Plan)!\nPrompt: " + promptText + "\nTokens used: " + totalTokens + "\nNote: Pro Plan has no token limit.";
    }

    public String display()
    {
        return "--- Pro Plan ---\n"
             + "Model Name     : " + getModelName() + "\n"
             + "Price (per 1L) : Rs. " + getPrice() + "\n"
             + "Parameters     : " + getParameterCount() + " Billion\n"
             + "Context Window : " + getContextWindow() + " tokens\n"
             + "Team Slots     : " + teamSlots + "\n"
             + "Team Members   : " + teamMembers.toString();
    }
}