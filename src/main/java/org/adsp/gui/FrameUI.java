package org.adsp.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;

public class FrameUI extends JFrame {
    public static final String VALIDATE_SAVE = "Validate & Save";
    public static final String EXIT = "Exit";
    public static final String VISA = "Visa";
    public static final String DISCOVER = "Discover";
    public static final String MASTER = "Master";

    private JComboBox<String> cmbCardType;
    private JTextField txtFirstName, txtLastName;
    private JTextField txtAddress, txtCity, txtState;
    private JTextField txtCardNumber, txtExpDate;

    private JLabel lblCardType;
    private JLabel lblFirstName, lblLastName;
    private JLabel lblAddress, lblCity, lblState;
    private JLabel lblCardNumber, lblExpDate;
    private JLabel lblResult, lblResultValue;

    JButton validateSaveButton, exitButton;

    public FrameUI() {
        super("Facade Pattern - Example");
        initComponents();
        setupLayout();
    }

    private void initComponents() {
        cmbCardType = new JComboBox<>();
        cmbCardType.addItem(FrameUI.VISA);
        cmbCardType.addItem(FrameUI.MASTER);
        cmbCardType.addItem(FrameUI.DISCOVER);

        txtFirstName = new JTextField(20);
        txtLastName = new JTextField(20);
        txtAddress = new JTextField(20);
        txtCity = new JTextField(20);
        txtState = new JTextField(20);
        txtCardNumber = new JTextField(20);
        txtExpDate = new JTextField(20);

        lblCardType = new JLabel("Card Type:");
        lblFirstName = new JLabel("First Name:");
        lblLastName = new JLabel("Last Name:");
        lblAddress = new JLabel("Address:");
        lblCity = new JLabel("City:");
        lblState = new JLabel("State:");
        lblCardNumber = new JLabel("Card Number:");
        lblExpDate = new JLabel("Exp Date:");
        lblResult = new JLabel("Result:");
        lblResultValue = new JLabel(" Please click on Validate & Save Button");

        validateSaveButton = new JButton(VALIDATE_SAVE);
        validateSaveButton.setMnemonic(KeyEvent.VK_V);
        exitButton = new JButton(EXIT);
        exitButton.setMnemonic(KeyEvent.VK_X);

        ButtonHandler objButtonHandler = new ButtonHandler(this);
        validateSaveButton.addActionListener(objButtonHandler);
        exitButton.addActionListener(objButtonHandler);
    }

    private void setupLayout() {
        JPanel UIPanel = new JPanel();
        GridBagLayout gridbag = new GridBagLayout();
        UIPanel.setLayout(gridbag);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;

        UIPanel.add(lblCardType);
        UIPanel.add(cmbCardType);
        UIPanel.add(lblFirstName);
        UIPanel.add(txtFirstName);
        UIPanel.add(lblLastName);
        UIPanel.add(txtLastName);
        UIPanel.add(lblAddress);
        UIPanel.add(txtAddress);
        UIPanel.add(lblCity);
        UIPanel.add(txtCity);
        UIPanel.add(lblState);
        UIPanel.add(txtState);
        UIPanel.add(lblCardNumber);
        UIPanel.add(txtCardNumber);
        UIPanel.add(lblExpDate);
        UIPanel.add(txtExpDate);
        UIPanel.add(lblResult);
        UIPanel.add(lblResultValue);

        UIPanel.add(validateSaveButton);
        UIPanel.add(exitButton);

        gbc.insets.top = 5;
        gbc.insets.bottom = 5;
        gbc.insets.left = 5;
        gbc.insets.right = 5;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gridbag.setConstraints(lblFirstName, gbc);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gridbag.setConstraints(txtFirstName, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gridbag.setConstraints(lblLastName, gbc);
        gbc.gridx = 1;
        gbc.gridy = 1;
        gridbag.setConstraints(txtLastName, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gridbag.setConstraints(lblAddress, gbc);
        gbc.gridx = 1;
        gbc.gridy = 2;
        gridbag.setConstraints(txtAddress, gbc);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gridbag.setConstraints(lblCity, gbc);
        gbc.gridx = 1;
        gbc.gridy = 3;
        gridbag.setConstraints(txtCity, gbc);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gridbag.setConstraints(lblState, gbc);
        gbc.gridx = 1;
        gbc.gridy = 4;
        gridbag.setConstraints(txtState, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gridbag.setConstraints(lblCardType, gbc);
        gbc.gridx = 1;
        gbc.gridy = 5;
        gridbag.setConstraints(cmbCardType, gbc);
        gbc.gridx = 0;
        gbc.gridy = 6;
        gridbag.setConstraints(lblCardNumber, gbc);
        gbc.gridx = 1;
        gbc.gridy = 6;
        gridbag.setConstraints(txtCardNumber, gbc);
        gbc.gridx = 0;
        gbc.gridy = 7;
        gridbag.setConstraints(lblExpDate, gbc);
        gbc.gridx = 1;
        gbc.gridy = 7;
        gridbag.setConstraints(txtExpDate, gbc);

        gbc.gridx = 0;
        gbc.gridy = 8;
        gridbag.setConstraints(lblResult, gbc);
        gbc.gridx = 1;
        gbc.gridy = 8;
        gridbag.setConstraints(lblResultValue, gbc);

        gbc.insets.left = 2;
        gbc.insets.right = 2;
        gbc.insets.top = 40;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.gridx = 0;
        gbc.gridy = 10;
        gridbag.setConstraints(validateSaveButton, gbc);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 1;
        gbc.gridy = 10;
        gridbag.setConstraints(exitButton, gbc);

        Container contentPane = getContentPane();
        contentPane.add(UIPanel, BorderLayout.CENTER);

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            SwingUtilities.updateComponentTreeUI(FrameUI.this);
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public String getFirstName() {
        return txtFirstName.getText();
    }

    public String getLastName() {
        return txtLastName.getText();
    }

    public String getAddress() {
        return txtAddress.getText();
    }

    public String getCity() {
        return txtCity.getText();
    }

    public String getAddrState() {
        return txtState.getText();
    }

    public String getCardNumber() {
        return txtCardNumber.getText();
    }

    public String getExpDate() {
        return txtExpDate.getText();
    }

    public String getCardType() {
        return (String) cmbCardType.getSelectedItem();
    }

    public void setResultDisplay(String msg) {
        lblResultValue.setText(msg);
    }
}
