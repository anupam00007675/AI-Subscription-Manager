package Coursework;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.io.*;

/**
 * Write a description of class SubscriptionGUI here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SubscriptionGUI extends JFrame
{
    private JTextField tfModelName, tfPrice, tfParameters, tfContextWindow;
    private JTextField tfPromptQuota, tfTeamSlots, tfPromptText;
    private JTextField tfResponseLength, tfTeamMember, tfIndex;
    private JTextArea  taOutput;

    private JButton btnAddPersonal, btnAddPro, btnDisplayAll, btnClear;
    private JButton btnGivePrompt, btnAddMember, btnRemoveMember;
    private JButton btnCheckPlan, btnExport, btnLoad;

    private ArrayList<AIModel> plans = new ArrayList<AIModel>();

    public SubscriptionGUI()
    {
        setTitle("AI Subscription Manager");
        setSize(700, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 8, 8));
        formPanel.setBorder(BorderFactory.createTitledBorder("Enter Plan Details"));

        formPanel.add(new JLabel("Model Name:"));
        tfModelName = new JTextField();
        formPanel.add(tfModelName);

        formPanel.add(new JLabel("Price (Rs. per 1 Lakh tokens):"));
        tfPrice = new JTextField();
        formPanel.add(tfPrice);

        formPanel.add(new JLabel("Parameters (Billions):"));
        tfParameters = new JTextField();
        formPanel.add(tfParameters);

        formPanel.add(new JLabel("Context Window (tokens):"));
        tfContextWindow = new JTextField();
        formPanel.add(tfContextWindow);

        formPanel.add(new JLabel("Token Quota (Personal Plan):"));
        tfPromptQuota = new JTextField();
        formPanel.add(tfPromptQuota);

        formPanel.add(new JLabel("Team Slots (Pro Plan):"));
        tfTeamSlots = new JTextField();
        formPanel.add(tfTeamSlots);

        formPanel.add(new JLabel("Prompt Text:"));
        tfPromptText = new JTextField();
        formPanel.add(tfPromptText);

        formPanel.add(new JLabel("Response Length (tokens):"));
        tfResponseLength = new JTextField();
        formPanel.add(tfResponseLength);

        formPanel.add(new JLabel("Team Member Name:"));
        tfTeamMember = new JTextField();
        formPanel.add(tfTeamMember);

        formPanel.add(new JLabel("Index Number:"));
        tfIndex = new JTextField();
        formPanel.add(tfIndex);

        add(formPanel, BorderLayout.NORTH);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Actions"));

        btnAddPersonal  = new JButton("Add Personal Plan");
        btnAddPro       = new JButton("Add Pro Plan");
        btnDisplayAll   = new JButton("Display All");
        btnClear        = new JButton("Clear");
        btnGivePrompt   = new JButton("Give a Prompt");
        btnAddMember    = new JButton("Add Team Member");
        btnRemoveMember = new JButton("Remove Team Member");
        btnCheckPlan    = new JButton("Check Plan Type");
        btnExport       = new JButton("Export to File");
        btnLoad         = new JButton("Load From File");

        buttonPanel.add(btnAddPersonal);
        buttonPanel.add(btnAddPro);
        buttonPanel.add(btnDisplayAll);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnGivePrompt);
        buttonPanel.add(btnAddMember);
        buttonPanel.add(btnRemoveMember);
        buttonPanel.add(btnCheckPlan);
        buttonPanel.add(btnExport);
        buttonPanel.add(btnLoad);

        add(buttonPanel, BorderLayout.CENTER);
        
        taOutput = new JTextArea(10, 30);
        taOutput.setEditable(false);
        add(new JScrollPane(taOutput), BorderLayout.SOUTH);
        
        btnAddPersonal.addActionListener(e -> addPersonalPlan());
        btnAddPro.addActionListener(e -> addProPlan());
        btnDisplayAll.addActionListener(e -> displayAll());
        btnClear.addActionListener(e -> clearFields());
        btnGivePrompt.addActionListener(e -> givePrompt());
        btnAddMember.addActionListener(e -> addTeamMember());
        btnRemoveMember.addActionListener(e -> removeTeamMember());
        btnCheckPlan.addActionListener(e -> checkPlanType());
        btnExport.addActionListener(e -> exportToFile());
        btnLoad.addActionListener(e -> loadFromFile());

        setVisible(true);
    }

    private int getDisplayNumber()
    {
        int displayNumber = -1;

        try
        {
            int entered = Integer.parseInt(tfIndex.getText());

            if (entered >= 0 && entered < plans.size())
            {
                displayNumber = entered;
            }
            else
            {
                JOptionPane.showMessageDialog(this, "Error: Index out of range. Valid range is 0 to " + (plans.size() - 1));
            }
        }
        catch (NumberFormatException e)
        {
            JOptionPane.showMessageDialog(this, "Error: Please enter a valid integer for the index.");
        }

        return displayNumber;
    }

    private void addPersonalPlan()
    {
        try
        {
            String name    = tfModelName.getText();
            double price   = Double.parseDouble(tfPrice.getText());
            int params     = Integer.parseInt(tfParameters.getText());
            int context    = Integer.parseInt(tfContextWindow.getText());
            int tokenQuota = Integer.parseInt(tfPromptQuota.getText());

            PersonalPlan pp = new PersonalPlan(name, price, params, context, tokenQuota);
            plans.add(pp);
            taOutput.setText("Personal Plan added successfully!\n\n" + pp.display());
        }
        catch (NumberFormatException e)
        {
            JOptionPane.showMessageDialog(this, "Error: Please enter valid numeric values.");
        }
    }

    private void addProPlan()
    {
        try
        {
            String name  = tfModelName.getText();
            double price = Double.parseDouble(tfPrice.getText());
            int params   = Integer.parseInt(tfParameters.getText());
            int context  = Integer.parseInt(tfContextWindow.getText());
            int slots    = Integer.parseInt(tfTeamSlots.getText());

            ProPlan pro = new ProPlan(name, price, params, context, slots);
            plans.add(pro);
            taOutput.setText("Pro Plan added successfully!\n\n" + pro.display());
        }
        catch (NumberFormatException e)
        {
            JOptionPane.showMessageDialog(this, "Error: Please enter valid numeric values.");
        }
    }

    private void displayAll()
    {
        if (plans.size() == 0)
        {
            taOutput.setText("No plans available yet.");
        }
        else
        {
            String output = "";
            for (int i = 0; i < plans.size(); i++)
            {
                output = output + "Index: " + i + "\n";
                output = output + plans.get(i).display() + "\n\n";
            }
            taOutput.setText(output);
        }
    }

    private void clearFields()
    {
        tfModelName.setText("");
        tfPrice.setText("");
        tfParameters.setText("");
        tfContextWindow.setText("");
        tfPromptQuota.setText("");
        tfTeamSlots.setText("");
        tfPromptText.setText("");
        tfResponseLength.setText("");
        tfTeamMember.setText("");
        tfIndex.setText("");
        taOutput.setText("");
    }
    
    private void givePrompt()
    {
        int index = getDisplayNumber();

        if (index != -1)
        {
            AIModel model = plans.get(index);

            if (model instanceof PersonalPlan)
            {
                PersonalPlan pp = (PersonalPlan) model;

                try
                {
                    String promptText  = tfPromptText.getText();
                    int responseLength = Integer.parseInt(tfResponseLength.getText());
                    String result      = pp.enterPrompt(promptText, responseLength);
                    taOutput.setText(result);
                }
                catch (NumberFormatException e)
                {
                    JOptionPane.showMessageDialog(this, "Error: Please enter a valid number for response length.");
                }
            }
            else
            {
                JOptionPane.showMessageDialog(this, "Error: Give Prompt is only available for Personal Plan.");
            }
        }
    }
    
    private void addTeamMember()
    {
        int index = getDisplayNumber();

        if (index != -1)
        {
            AIModel model = plans.get(index);

            if (model instanceof ProPlan)
            {
                ProPlan pro   = (ProPlan) model;
                String member = tfTeamMember.getText();
                String result = pro.addTeamMember(member);
                taOutput.setText(result);
            }
            else
            {
                JOptionPane.showMessageDialog(this, "Error: Team collaboration is only available for Pro Plan.");
            }
        }
    }

    private void removeTeamMember()
    {
        int index = getDisplayNumber();

        if (index != -1)
        {
            AIModel model = plans.get(index);

            if (model instanceof ProPlan)
            {
                ProPlan pro   = (ProPlan) model;
                String member = tfTeamMember.getText();
                String result = pro.removeTeamMember(member);
                taOutput.setText(result);
            }
            else
            {
                JOptionPane.showMessageDialog(this, "Error: Team collaboration is only available for Pro Plan.");
            }
        }
    }

    private void checkPlanType()
    {
        int index = getDisplayNumber();

        if (index != -1)
        {
            AIModel model = plans.get(index);

            if (model instanceof PersonalPlan)
            {
                JOptionPane.showMessageDialog(this, "Plan at index " + index + " is a Personal Plan.");
            }
            else if (model instanceof ProPlan)
            {
                JOptionPane.showMessageDialog(this, "Plan at index " + index + " is a Pro Plan.");
            }
            else
            {
                JOptionPane.showMessageDialog(this, "Plan type is unknown.");
            }
        }
    }

    private void exportToFile()
    {
        try
        {
            FileWriter fw     = new FileWriter("Coursework/subscriptions.txt");
            BufferedWriter bw = new BufferedWriter(fw);

            for (int i = 0; i < plans.size(); i++)
            {
                bw.write("Index: " + i);
                bw.newLine();
                bw.write(plans.get(i).display());
                bw.newLine();
                bw.write("-----------------------------");
                bw.newLine();
            }

            bw.close();
            JOptionPane.showMessageDialog(this, "Data exported successfully to subscriptions.txt");
        }
        catch (IOException e)
        {
            JOptionPane.showMessageDialog(this, "Error writing file: " + e.getMessage());
        }
    }

    private void loadFromFile()
    {
        try
        {
            FileReader fr     = new FileReader("Coursework/subscriptions.txt");
            BufferedReader br = new BufferedReader(fr);

            String line;
            String content = "";

            while ((line = br.readLine()) != null)
            {
                content = content + line + "\n";
            }

            br.close();

            JFrame loadFrame      = new JFrame("Loaded Subscription Data");
            JTextArea loadArea    = new JTextArea(content);
            loadArea.setEditable(false);
            loadFrame.add(new JScrollPane(loadArea));
            loadFrame.setSize(500, 400);
            loadFrame.setLocationRelativeTo(null);
            loadFrame.setVisible(true);
        }
        catch (IOException e)
        {
            JOptionPane.showMessageDialog(this, "Error reading file: " + e.getMessage());
        }
    }

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() ->
        {
            new SubscriptionGUI().setVisible(true);
        });
    }
}