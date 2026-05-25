package Coursework;


/**
 * Write a description of class ProPlan here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PersonalPlan extends AIModel
{
    private int availableTokens;

    public PersonalPlan(String modelName, double price, int parameterCount, int contextWindow, int availableTokens)
    {
        super(modelName, price, parameterCount, contextWindow);
        this.availableTokens = availableTokens;
    }

    public int getAvailableTokens()
    {
        return availableTokens;
    }

    public String purchaseTokens(int extraTokens)
    {
        if (extraTokens < 0)
        {
            return "Error: Please enter a positive value or consider upgrading to Pro Plan.";
        }
        else
        {
            availableTokens = availableTokens + extraTokens;
            return "Success: " + extraTokens + " tokens added. Total available tokens: " + availableTokens;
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

        if (availableTokens < totalTokens)
        {
            return "Error: Not enough tokens. Available: " + availableTokens + ". Required: " + totalTokens + ". Please purchase more tokens.";
        }
        else
        {
            availableTokens = availableTokens - totalTokens;
            return "Prompt submitted successfully!\nPrompt: " + promptText + "\nTokens used: " + totalTokens + "\nRemaining tokens: " + availableTokens;
        }
    }

    public String display()
    {
        return "--- Personal Plan ---\n"
             + "Model Name     : " + getModelName() + "\n"
             + "Price (per 1L) : Rs. " + getPrice() + "\n"
             + "Parameters     : " + getParameterCount() + " Billion\n"
             + "Context Window : " + getContextWindow() + " tokens\n"
             + "Available Tokens: " + availableTokens;
    }
}