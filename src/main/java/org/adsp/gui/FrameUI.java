package org.adsp.gui;

import org.adsp.patterns.structural.Adapter.Customer;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;

public class FrameUI extends JFrame {
    public static final String newline = "\n";
    public static final String VALIDATE = "Validate";
    public static final String EXIT = "Exit";

    private JComboBox<String> cmbAddressType;
    private JTextField txtCustomerName, txtAddress, txtZip, txtState;
    private JLabel lblCustomerName, lblAddress;
    private JLabel lblZip, lblState, lblType;
    private JLabel lblResult, lblResultValue;

    JButton validateButton, exitButton;

    public FrameUI() {
        super("Adapter Pattern - Example");
        initComponents();
        setupLayout();
    }

    private void initComponents() {
        cmbAddressType = new JComboBox();
        cmbAddressType.addItem(Customer.US);
        cmbAddressType.addItem(Customer.CANADA);

        txtCustomerName = new JTextField(20);
        txtAddress = new JTextField(20);
        txtZip = new JTextField(10);
        txtState = new JTextField(10);

        lblCustomerName = new JLabel("Customer Name:");
        lblAddress = new JLabel("Address:");
        lblZip = new JLabel("Zip/PostalCode:");
        lblState = new JLabel("State/Province:");
        lblType = new JLabel("Address Type:");
        lblResult = new JLabel("Result:");
        lblResultValue = new JLabel("Click the Validate Button");

        validateButton = new JButton(FrameUI.VALIDATE);
        validateButton.setMnemonic(KeyEvent.VK_V);

        exitButton = new JButton(FrameUI.EXIT);
        exitButton.setMnemonic(KeyEvent.VK_X);

        ButtonHandler objButtonHandler = new ButtonHandler(this);
        validateButton.addActionListener(objButtonHandler);
        exitButton.addActionListener(objButtonHandler);
    }

    private void setupLayout() {
        JPanel UIPanel = new JPanel();
        GridBagLayout gridbag = new GridBagLayout();
        UIPanel.setLayout(gridbag);
        GridBagConstraints gbc = new GridBagConstraints();

        UIPanel.add(lblCustomerName);
        UIPanel.add(txtCustomerName);
        UIPanel.add(lblAddress);
        UIPanel.add(txtAddress);
        UIPanel.add(lblZip);
        UIPanel.add(txtZip);
        UIPanel.add(lblState);
        UIPanel.add(txtState);
        UIPanel.add(lblType);
        UIPanel.add(cmbAddressType);
        UIPanel.add(lblResult);
        UIPanel.add(lblResultValue);

        UIPanel.add(validateButton);
        UIPanel.add(exitButton);

        gbc.insets.top = 5;
        gbc.insets.bottom = 5;
        gbc.insets.left = 5;
        gbc.insets.right = 5;

        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gridbag.setConstraints(lblCustomerName, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gridbag.setConstraints(txtCustomerName, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gridbag.setConstraints(lblAddress, gbc);
        gbc.gridx = 1;
        gbc.gridy = 1;
        gridbag.setConstraints(txtAddress, gbc);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gridbag.setConstraints(lblZip, gbc);
        gbc.gridx = 1;
        gbc.gridy = 2;
        gridbag.setConstraints(txtZip, gbc);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gridbag.setConstraints(lblState, gbc);
        gbc.gridx = 1;
        gbc.gridy = 3;
        gridbag.setConstraints(txtState, gbc);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gridbag.setConstraints(lblType, gbc);
        gbc.gridx = 1;
        gbc.gridy = 4;
        gridbag.setConstraints(cmbAddressType, gbc);
        gbc.gridx = 0;
        gbc.gridy = 5;
        gridbag.setConstraints(lblResult, gbc);
        gbc.gridx = 1;
        gbc.gridy = 5;
        gridbag.setConstraints(lblResultValue, gbc);

        gbc.insets.left = 2;
        gbc.insets.right = 2;
        gbc.insets.top = 40;

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(validateButton);
        buttonPanel.add(exitButton);
        UIPanel.add(buttonPanel);
        gbc.gridx = 1;
        gbc.gridy = 6;
        gridbag.setConstraints(buttonPanel, gbc);

        Container contentPane = getContentPane();
        contentPane.add(UIPanel, BorderLayout.CENTER);

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            SwingUtilities.updateComponentTreeUI(FrameUI.this);
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public String getCustomerName() {
        return txtCustomerName.getText();
    }

    public String getAddress() {
        return txtAddress.getText();
    }

    public String getZip() {
        return txtZip.getText();
    }

    public String getAddrState() {
        return txtState.getText();
    }

    public String getAddressType() {
        return (String) cmbAddressType.getSelectedItem();
    }

    public void setResultValue(String str) {
        lblResultValue.setText(str);
    }
}
