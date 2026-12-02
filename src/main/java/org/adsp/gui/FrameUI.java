package org.adsp.gui;

import org.adsp.patterns.behavioral.mediator.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;

public class FrameUI extends JFrame {
  public static final String UPLOAD = "Upload";
  public static final String DOWNLOAD = "Download";
  public static final String DELETE = "Delete";
  public static final String EXIT = "Exit";

  private final Mediator mediator = new Mediator();

  private LocalList localList;
  private RemoteList remoteList;

  private DefaultListModel<String> defLocalList;
  private DefaultListModel<String> defRemoteList;

  private UploadButton btnUpload;
  private DownloadButton btnDownload;
  private DeleteButton btnDelete;
  private ExitButton exitButton;

  private JScrollPane spLocalList, spRemoteList;

  private JLabel lblLocalList, lblRemoteList, lblSpacer;

  public FrameUI() {
    super("Mediator Pattern - Example");
    initComponents();
    setupLayout();
    initialize();
    configureLookAndFeel();
  }

  private void initComponents() {
    defLocalList = new DefaultListModel<>();
    defRemoteList = new DefaultListModel<>();
    localList = new LocalList(defLocalList, mediator);
    remoteList = new RemoteList(defRemoteList, mediator);

    localList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    localList.setSelectedIndex(-1);

    remoteList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    remoteList.setSelectedIndex(-1);

    spLocalList = new JScrollPane(localList);
    spRemoteList = new JScrollPane(remoteList);

    lblLocalList = new JLabel("Local List:");
    lblRemoteList = new JLabel("Remote List:");
    lblSpacer = new JLabel(" ");

    btnUpload = new UploadButton(UPLOAD, mediator);
    btnDownload = new DownloadButton(DOWNLOAD, mediator);
    btnDelete = new DeleteButton(DELETE, mediator);
    exitButton = new ExitButton(EXIT);

    btnUpload.setMnemonic(KeyEvent.VK_U);
    btnDownload.setMnemonic(KeyEvent.VK_N);
    btnDelete.setMnemonic(KeyEvent.VK_D);
    exitButton.setMnemonic(KeyEvent.VK_X);

    ButtonHandler buttonHandler = new ButtonHandler();
    ListHandler listHandler = new ListHandler();

    btnUpload.addActionListener(buttonHandler);
    btnDownload.addActionListener(buttonHandler);
    btnDelete.addActionListener(buttonHandler);
    exitButton.addActionListener(buttonHandler);

    localList.addListSelectionListener(listHandler);
    remoteList.addListSelectionListener(listHandler);

    btnUpload.setEnabled(false);
    btnDownload.setEnabled(false);
    btnDelete.setEnabled(false);
  }

  private void setupLayout() {
    JPanel uiPanel = new JPanel();
    GridBagLayout gridbag2 = new GridBagLayout();
    uiPanel.setLayout(gridbag2);
    GridBagConstraints gbc2 = new GridBagConstraints();
    uiPanel.add(lblLocalList);
    uiPanel.add(lblRemoteList);
    uiPanel.add(spLocalList);
    uiPanel.add(spRemoteList);
    uiPanel.add(lblSpacer);
    gbc2.gridx = 0;
    gbc2.gridy = 0;
    gridbag2.setConstraints(lblLocalList, gbc2);
    gbc2.gridx = 1;
    gbc2.gridy = 0;
    gridbag2.setConstraints(lblSpacer, gbc2);

    gbc2.gridx = 5;
    gbc2.gridy = 0;
    gridbag2.setConstraints(lblRemoteList, gbc2);
    gbc2.gridx = 0;
    gbc2.gridy = 1;
    gridbag2.setConstraints(spLocalList, gbc2);
    gbc2.gridx = 5;
    gbc2.gridy = 1;
    gridbag2.setConstraints(spRemoteList, gbc2);

    JPanel buttonPanel = new JPanel();

    GridBagLayout gridbag = new GridBagLayout();
    buttonPanel.setLayout(gridbag);
    GridBagConstraints gbc = new GridBagConstraints();

    buttonPanel.add(uiPanel);
    buttonPanel.add(btnUpload);
    buttonPanel.add(btnDownload);
    buttonPanel.add(btnDelete);
    buttonPanel.add(exitButton);

    gbc.insets.top = 5;
    gbc.insets.bottom = 5;
    gbc.insets.left = 5;
    gbc.insets.right = 5;

    gbc.anchor = GridBagConstraints.WEST;
    gbc.gridx = 1;
    gbc.gridy = 0;
    gridbag.setConstraints(btnUpload, gbc);
    gbc.gridx = 2;
    gridbag.setConstraints(btnDownload, gbc);
    gbc.gridx = 3;
    gridbag.setConstraints(btnDelete, gbc);
    gbc.gridx = 4;
    gridbag.setConstraints(exitButton, gbc);
    gbc.gridx = 0;
    gbc.gridy = 1;
    gridbag.setConstraints(uiPanel, gbc);

    Container contentPane = getContentPane();
    contentPane.add(uiPanel, BorderLayout.CENTER);
    contentPane.add(buttonPanel, BorderLayout.SOUTH);
  }

  private void initialize() {
    defLocalList.addElement("first.html");
    defLocalList.addElement("second.html");
    defLocalList.addElement("third.html");
    defLocalList.addElement("fourth.html");
    defLocalList.addElement("fifth.html");
    defLocalList.addElement("Design Patterns 1.html");

    defRemoteList.addElement("sixth.html");
    defRemoteList.addElement("seventh.html");
    defRemoteList.addElement("eighth.html");
    defRemoteList.addElement("ninth.html");
    defRemoteList.addElement("Design Patterns 2.html");
  }

  private void configureLookAndFeel() {
    try {
      UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
      SwingUtilities.updateComponentTreeUI(this);
    } catch (Exception ex) {
      System.out.println(ex);
    }
  }
}