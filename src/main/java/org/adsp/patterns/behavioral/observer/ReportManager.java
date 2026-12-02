package org.adsp.patterns.behavioral.observer;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.util.Vector;

public class ReportManager extends JFrame implements Observable {

  public static final String SET_OK = "OK";
  public static final String EXIT = "Exit";

  private final JComboBox<String> cmbDepartmentList;
  private final JButton btnOK;
  private final JButton btnExit;

  private final Vector<Observer> observersList;

  private String department;

  public ReportManager() {
    super("Observer Pattern - Example");

    observersList = new Vector<>();
    cmbDepartmentList = new JComboBox<>();
    btnOK = new JButton(SET_OK);
    btnOK.setMnemonic(KeyEvent.VK_S);

    btnExit = new JButton(EXIT);
    btnExit.setMnemonic(KeyEvent.VK_X);

    initComponents();
    setupLayout();
    initialize();
    configureLookAndFeel();

    setSize(250, 200);
    setVisible(true);
  }

  private void initComponents() {
    ButtonHandler buttonHandler = new ButtonHandler(this);
    btnOK.addActionListener(buttonHandler);
    btnExit.addActionListener(buttonHandler);
  }

  private void setupLayout() {
    JLabel lblDepartmentList = new JLabel("Select a Department:");

    JPanel buttonPanel = new JPanel();

    GridBagLayout gridbag = new GridBagLayout();
    buttonPanel.setLayout(gridbag);

    GridBagConstraints gbc = new GridBagConstraints();

    buttonPanel.add(lblDepartmentList);
    buttonPanel.add(cmbDepartmentList);
    buttonPanel.add(btnOK);
    buttonPanel.add(btnExit);

    gbc.insets.top = 5;
    gbc.insets.bottom = 5;
    gbc.insets.left = 5;
    gbc.insets.right = 5;

    gbc.gridx = 0;
    gbc.gridy = 0;
    gridbag.setConstraints(lblDepartmentList, gbc);

    gbc.anchor = GridBagConstraints.WEST;
    gbc.gridx = 1;
    gridbag.setConstraints(cmbDepartmentList, gbc);

    gbc.anchor = GridBagConstraints.EAST;
    gbc.insets.left = 2;
    gbc.insets.right = 2;
    gbc.insets.top = 40;

    gbc.gridx = 0;
    gbc.gridy = 6;
    gridbag.setConstraints(btnOK, gbc);

    gbc.anchor = GridBagConstraints.WEST;
    gbc.gridx = 1;
    gbc.gridy = 6;
    gridbag.setConstraints(btnExit, gbc);

    Container contentPane = getContentPane();
    contentPane.add(buttonPanel, BorderLayout.CENTER);
  }

  private void initialize() {
    cmbDepartmentList.addItem("HardWare");
    cmbDepartmentList.addItem("Electronics");
    cmbDepartmentList.addItem("Furniture");
  }

  private void configureLookAndFeel() {
    try {
      UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
      SwingUtilities.updateComponentTreeUI(this);
    } catch (Exception ex) {
      System.out.println(ex);
    }
  }

  @Override
  public void register(Observer observer) {
    observersList.add(observer);
  }

  @Override
  public void notifyObservers() {
    for (Observer observer : observersList) {
      observer.refreshData(this);
    }
  }

  public String getDepartment() {
    return department;
  }

  public void setDepartment(String department) {
    this.department = department;
  }

  class ButtonHandler implements ActionListener {
    private final ReportManager subject;

    ButtonHandler(ReportManager manager) {
      this.subject = manager;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

      if (EXIT.equals(e.getActionCommand())) {
        System.exit(0);
      }

      if (SET_OK.equals(e.getActionCommand())) {
        String department = (String) cmbDepartmentList.getSelectedItem();
        subject.setDepartment(department);
        subject.notifyObservers();
      }
    }
  }
}