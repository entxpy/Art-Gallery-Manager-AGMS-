package utils;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;


public class ArtGalleryGUI extends JFrame {
    
    // Text fields
    private JTextField visitorIdField;
    private JTextField fullNameField;
    private JTextField contactField;
    private JTextField ticketCostField;
    private JTextField artworkNameField;
    private JTextField artworkPriceField;
    private JTextField cancelReasonField;
    
    // Radio buttons for gender
    private JRadioButton maleRadio;
    private JRadioButton femaleRadio;
    private JRadioButton otherRadio;
    
    // Combo boxes for date and ticket type
    private JComboBox<String> dayCombo;
    private JComboBox<String> monthCombo;
    private JComboBox<String> yearCombo;
    private JComboBox<String> ticketTypeCombo;
    
    // Output area
    private JTextArea outputArea;
    
    // List to store visitors
    private ArrayList<ArtGalleryVisitor> visitors = new ArrayList<>();
    
    public ArtGalleryGUI() {
        // Basic window setup
        setTitle("Art Gallery Visitor System");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);
        
        // Create input panel
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(13, 2));
        inputPanel.setBackground(Color.WHITE);
        inputPanel.setBorder(new LineBorder(Color.BLACK, 2));
        
        // Add components to input panel
        inputPanel.add(new JLabel("Visitor ID:"));
        visitorIdField = new JTextField();
        inputPanel.add(visitorIdField);
        
        inputPanel.add(new JLabel("Full Name:"));
        fullNameField = new JTextField();
        inputPanel.add(fullNameField);
        
        inputPanel.add(new JLabel("Gender:"));
        JPanel genderPanel = new JPanel();
        genderPanel.setBackground(Color.WHITE);
        maleRadio = new JRadioButton("Male");
        femaleRadio = new JRadioButton("Female");
        otherRadio = new JRadioButton("Other");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        genderGroup.add(otherRadio);
        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);
        genderPanel.add(otherRadio);
        inputPanel.add(genderPanel);
        
        inputPanel.add(new JLabel("Contact Number:"));
        contactField = new JTextField();
        inputPanel.add(contactField);
        
        inputPanel.add(new JLabel("Registration Date:"));
        JPanel datePanel = new JPanel();
        datePanel.setBackground(Color.WHITE);
        // Day Combo
        String[] days = new String[31];
        for (int i = 0; i < 31; i++) {
            days[i] = String.valueOf(i + 1);
        }
        dayCombo = new JComboBox<>(days);

        // Month Combo
        String[] months = new String[12];
        for (int i = 0; i < 12; i++) {
            months[i] = String.valueOf(i + 1);
        }
        monthCombo = new JComboBox<>(months);

        // Year Combo
        String[] years = new String[31];
        for (int i = 0; i < 31; i++) {
            years[i] = String.valueOf(2000 + i);
        }
        yearCombo = new JComboBox<>(years);
        datePanel.add(dayCombo);
        datePanel.add(monthCombo);
        datePanel.add(yearCombo);
        inputPanel.add(datePanel);
        
        inputPanel.add(new JLabel("Ticket Type:"));
        ticketTypeCombo = new JComboBox<>(new String[]{"Standard", "Elite"});
        ticketTypeCombo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (ticketTypeCombo.getSelectedItem().equals("Standard")) {
                    ticketCostField.setText("1000");
                } else {
                    ticketCostField.setText("2000");
                }
            }
        });
        inputPanel.add(ticketTypeCombo);
        
        inputPanel.add(new JLabel("Ticket Cost:"));
        ticketCostField = new JTextField();
        ticketCostField.setEditable(false);
        inputPanel.add(ticketCostField);
        
        inputPanel.add(new JLabel("Artwork Name:"));
        artworkNameField = new JTextField();
        inputPanel.add(artworkNameField);
        
        inputPanel.add(new JLabel("Artwork Price:"));
        artworkPriceField = new JTextField();
        inputPanel.add(artworkPriceField);
        
        inputPanel.add(new JLabel("Cancellation Reason:"));
        cancelReasonField = new JTextField();
        inputPanel.add(cancelReasonField);
        
        add(inputPanel, BorderLayout.NORTH);
        
        // Create button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 3, 5, 5));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(new LineBorder(Color.BLACK, 2));
        
        // New button labels and order
        String[] buttonLabels = {
            "Register Visitor", "Record Visit", "Purchase Artwork",
            "Assign Art Advisor", "Verify Upgrade Eligibility", "Compute Discount",
            "Get Reward Points", "Cancel Purchase", "Print Invoice",
            "Show Visitor Info", "Reset Form", "Export Visitor Data", "Import Visitor Data"
        };

        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.setBackground(Color.BLACK);
            button.setForeground(Color.WHITE);
            button.addActionListener(new ButtonClickListener());
            buttonPanel.add(button);
        }
        
        add(buttonPanel, BorderLayout.CENTER);
        
        // Create output area
        outputArea = new JTextArea(10, 80);
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(new LineBorder(Color.BLACK, 2));
        add(scrollPane, BorderLayout.SOUTH);
        
        // Initialize ticket cost
        ticketTypeCombo.setSelectedIndex(0);
        ticketCostField.setText("1000");
        
        setVisible(true);
        System.out.println("GUI launched!");  // Debug print
    }
    
    // Button click listener class
    private class ButtonClickListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();
            
            try {
                if (command.equals("Reset Form")) {
                    clearAllFields();
                    return;
                }
                
                if (command.equals("Import Visitor Data")) {
                    readVisitorDataFromFile();
                    return;
                }
                
                // Check if visitor ID is entered
                if (visitorIdField.getText().trim().isEmpty()) {
                    showMessage("Please enter Visitor ID");
                    return;
                }
                
                // Get basic visitor info
                int visitorId = Integer.parseInt(visitorIdField.getText().trim());
                String fullName = fullNameField.getText().trim();
                String contact = contactField.getText().trim();
                
                // Get gender
                String gender = "";
                if (maleRadio.isSelected()) {
                    gender = "Male";
                } else if (femaleRadio.isSelected()) {
                    gender = "Female";
                } else if (otherRadio.isSelected()) {
                    gender = "Other";
                }
                
                // Get date
                String date = dayCombo.getSelectedItem() + "/" + 
                             monthCombo.getSelectedItem() + "/" + 
                             yearCombo.getSelectedItem();
                
                // Get ticket type
                String ticketType = (String) ticketTypeCombo.getSelectedItem();
                
                // Get artwork info if needed
                String artworkName = artworkNameField.getText().trim();
                double artworkPrice = 0;
                if (!artworkPriceField.getText().isEmpty()) {
                    artworkPrice = Double.parseDouble(artworkPriceField.getText().trim());
                }
                
                // Find visitor in list
                ArtGalleryVisitor visitor = findVisitorById(visitorId);
                
                // Handle different button commands
                switch (command) {
                    case "Register Visitor":
                        if (visitor != null) {
                            showMessage("Visitor with this ID already exists!");
                            return;
                        }
                        
                        if (ticketType.equals("Standard")) {
                            visitor = new StandardVisitor(visitorId, fullName, gender, contact, date);
                        } else {
                            visitor = new EliteVisitor(visitorId, fullName, gender, contact, date);
                        }
                        
                        visitors.add(visitor);
                        showMessage("Visitor added successfully!");
                        break;
                        
                    case "Record Visit":
                        if (visitor == null) {
                            showMessage("Visitor not found!");
                            return;
                        }
                        
                        visitor.logVisit();
                        showMessage("Visit logged for visitor ID: " + visitorId);
                        break;
                        
                    case "Purchase Artwork":
                        if (visitor == null) {
                            showMessage("Visitor not found!");
                            return;
                        }
                        
                        if (artworkName.isEmpty() || artworkPrice <= 0) {
                            showMessage("Please enter valid artwork details");
                            return;
                        }
                        
                        String buyResult = visitor.buyProduct(artworkName, artworkPrice);
                        showMessage(buyResult);
                        break;
                        
                    case "Assign Art Advisor":
                        if (visitor instanceof EliteVisitor) {
                            EliteVisitor eliteVisitor = (EliteVisitor) visitor;
                            eliteVisitor.assignPersonalArtAdvisor();
                            showMessage("Personal art advisor assigned!");
                        } else {
                            showMessage("Only Elite visitors can have personal art advisors!");
                        }
                        break;
                        
                    case "Verify Upgrade Eligibility":
                        if (visitor instanceof StandardVisitor) {
                            StandardVisitor standardVisitor = (StandardVisitor) visitor;
                            standardVisitor.checkDiscountUpgrade();
                            showMessage("Upgrade eligibility checked!");
                        } else {
                            showMessage("Only Standard visitors can check for upgrades!");
                        }
                        break;
                        
                    case "Compute Discount":
                        if (visitor == null) {
                            showMessage("Visitor not found!");
                            return;
                        }
                        
                        double discount = visitor.calculateDiscount();
                        showMessage("Discount amount: $" + discount);
                        break;
                        
                    case "Get Reward Points":
                        if (visitor == null) {
                            showMessage("Visitor not found!");
                            return;
                        }
                        
                        double points = visitor.calculateRewardPoint();
                        showMessage("Reward points: " + points);
                        break;
                        
                    case "Cancel Purchase":
                        if (visitor == null) {
                            showMessage("Visitor not found!");
                            return;
                        }
                        
                        if (artworkName.isEmpty() || cancelReasonField.getText().trim().isEmpty()) {
                            showMessage("Please enter artwork name and cancellation reason");
                            return;
                        }
                        
                        String cancelResult = visitor.cancelProduct(artworkName, cancelReasonField.getText().trim());
                        showMessage(cancelResult);
                        break;
                        
                    case "Print Invoice":
                        if (visitor == null) {
                            showMessage("Visitor not found!");
                            return;
                        }
                        
                        // Redirect System.out to capture the bill
                        ByteArrayOutputStream baos = new ByteArrayOutputStream();
                        PrintStream ps = new PrintStream(baos);
                        PrintStream old = System.out;
                        System.setOut(ps);
                        
                        visitor.generateBill();
                        
                        System.out.flush();
                        System.setOut(old);
                        
                        String billText = baos.toString();
                        outputArea.setText(billText);
                        
                        // Save bill to file
                        try (PrintWriter writer = new PrintWriter("Bill_" + visitorId + ".txt")) {
                            writer.println(billText);
                            showMessage("Bill saved to file!");
                        } catch (FileNotFoundException ex) {
                            showMessage("Error saving bill to file: " + ex.getMessage());
                        }
                        break;
                        
                    case "Show Visitor Info":
                        if (visitor == null) {
                            showMessage("Visitor not found!");
                            return;
                        }
                        
                        outputArea.setText(visitor.display());
                        break;
                        
                    case "Export Visitor Data":
                        saveVisitorDataToFile();
                        showMessage("Visitor data saved to file!");
                        break;
                }
                
            } catch (NumberFormatException ex) {
                showMessage("Please enter valid numbers where required!");
            } catch (Exception ex) {
                showMessage("Error: " + ex.getMessage());
                ex.printStackTrace();
            }
        }
    }
    
    // Helper method to find visitor by ID
    private ArtGalleryVisitor findVisitorById(int id) {
        for (ArtGalleryVisitor visitor : visitors) {
            if (visitor.getVisitorId() == id) {
                return visitor;
            }
        }
        return null;
    }
    
    // Method to clear all input fields
    private void clearAllFields() {
        visitorIdField.setText("");
        fullNameField.setText("");
        contactField.setText("");
        artworkNameField.setText("");
        artworkPriceField.setText("");
        cancelReasonField.setText("");
        maleRadio.setSelected(false);
        femaleRadio.setSelected(false);
        otherRadio.setSelected(false);
        ticketTypeCombo.setSelectedIndex(0);
        dayCombo.setSelectedIndex(0);
        monthCombo.setSelectedIndex(0);
        yearCombo.setSelectedIndex(0);
        outputArea.setText("");
    }
    
    // Method to save visitor data to file
    private void saveVisitorDataToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("VisitorDetails.txt"))) {
            for (ArtGalleryVisitor visitor : visitors) {
                writer.write(visitor.getVisitorId() + ",");
                writer.write(visitor.getFullName() + ",");
                writer.write(visitor.getGender() + ",");
                writer.write(visitor.getContactNumber() + ",");
                writer.write(visitor.getRegistrationDate() + ",");
                writer.write(visitor.getTicketType() + ",");
                writer.write(visitor.getTicketCost() + ",");
                writer.write(visitor.getVisitCount() + ",");
                writer.write(visitor.getRewardPoints() + ",");
                writer.write(visitor.getIsActive() + ",");
                writer.write(visitor.getDiscountAmount() + ",");
                writer.write(visitor.getFinalPrice() + "\n");
            }
        } catch (IOException ex) {
            showMessage("Error saving file: " + ex.getMessage());
        }
    }
    
    // Method to read visitor data from file
    private void readVisitorDataFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("VisitorDetails.txt"))) {
            visitors.clear();
            outputArea.setText("");
            
            // Add header to output
            outputArea.append(String.format("%-5s %-15s %-10s %-15s %-15s %-10s %-10s %-10s %-10s %-10s %-10s %-10s\n",
                "ID", "Name", "Gender", "Phone", "Date", "Type", "Price", "Visits", "Rewards", "Active", "Discount", "Final"));
            
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 12) continue;
                
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                String gender = parts[2];
                String contact = parts[3];
                String date = parts[4];
                String type = parts[5];
                
                ArtGalleryVisitor visitor;
                if (type.equals("Standard")) {
                    visitor = new StandardVisitor(id, name, gender, contact, date);
                } else {
                    visitor = new EliteVisitor(id, name, gender, contact, date);
                }
                
                visitors.add(visitor);
                
                // Add to output
                outputArea.append(String.format("%-5s %-15s %-10s %-15s %-15s %-10s %-10s %-10s %-10s %-10s %-10s %-10s\n",
                    parts[0], parts[1], parts[2], parts[3], parts[4], parts[5], 
                    parts[6], parts[7], parts[8], parts[9], parts[10], parts[11]));
            }
            
            showMessage("Visitor data loaded from file!");
        } catch (FileNotFoundException ex) {
            showMessage("File not found! Please save data first.");
        } catch (IOException ex) {
            showMessage("Error reading file: " + ex.getMessage());
        } catch (NumberFormatException ex) {
            showMessage("Error in file format: Invalid number");
        }
    }
    
    // Helper method to show messages
    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
        outputArea.append(message + "\n");
    }
    
    public static void main(String[] args) {
        new ArtGalleryGUI();

        
    }
}
