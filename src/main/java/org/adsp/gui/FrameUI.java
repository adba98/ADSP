package org.adsp.gui;

import org.adsp.patterns.behavioral.command.DeleteButton;
import org.adsp.patterns.behavioral.command.DownloadButton;
import org.adsp.patterns.behavioral.command.ExitButton;
import org.adsp.patterns.behavioral.command.UploadButton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;

public class FrameUI extends JFrame {
    public static final String UPLOAD = "Upload";
    public static final String DOWNLOAD = "Download";
    public static final String DELETE = "Delete";
    public static final String EXIT = "Exit";

    private JList<String> localList;
    private JList<String> remoteList;
    private DefaultListModel<String> defLocalList, defRemoteList;
    private UploadButton btnUpload;
    private DownloadButton btnDownload;
    private DeleteButton btnDelete;
    private ExitButton exitButton;

    JScrollPane spLocalList, spRemoteList;
    JLabel lblLocalList, lblRemoteList, lblSpacer;

    public FrameUI() {
        super("Command Pattern - Example");
        initComponents();
        setupLayout();
    }

    private void initComponents() {
        defLocalList = new DefaultListModel<>();
        defRemoteList = new DefaultListModel<>();
        localList = new JList<>(defLocalList);
        remoteList = new JList<>(defRemoteList);

        localList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        localList.setSelectedIndex(-1);
        spLocalList = new JScrollPane(localList);

        remoteList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        remoteList.setSelectedIndex(-1);
        spRemoteList = new JScrollPane(remoteList);

        lblLocalList = new JLabel("Local List:");
        lblRemoteList = new JLabel("Remote List:");
        lblSpacer = new JLabel("         ");

        btnUpload = new UploadButton(FrameUI.UPLOAD, localList, remoteList);
        btnUpload.setMnemonic(KeyEvent.VK_U);
        btnDownload = new DownloadButton(FrameUI.DOWNLOAD, localList, remoteList);
        btnDownload.setMnemonic(KeyEvent.VK_N);
        btnDelete = new DeleteButton(FrameUI.DELETE, localList, remoteList);
        btnDelete.setMnemonic(KeyEvent.VK_D);
        exitButton = new ExitButton(FrameUI.EXIT);
        exitButton.setMnemonic(KeyEvent.VK_X);

        ButtonHandler objButtonHandler = new ButtonHandler();
        btnUpload.addActionListener(objButtonHandler);
        btnDownload.addActionListener(objButtonHandler);
        btnDelete.addActionListener(objButtonHandler);
        exitButton.addActionListener(objButtonHandler);
    }

    private void setupLayout() {
        JPanel UIPanel = new JPanel();

        GridBagLayout gridbag2 = new GridBagLayout();
        UIPanel.setLayout(gridbag2);
        GridBagConstraints gbc2 = new GridBagConstraints();
        UIPanel.add(lblLocalList);
        UIPanel.add(lblRemoteList);
        UIPanel.add(spLocalList);
        UIPanel.add(spRemoteList);
        UIPanel.add(lblSpacer);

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
        buttonPanel.add(UIPanel);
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
        gbc.gridy = 0;
        gridbag.setConstraints(btnDownload, gbc);
        gbc.gridx = 3;
        gbc.gridy = 0;
        gridbag.setConstraints(btnDelete, gbc);
        gbc.gridx = 4;
        gbc.gridy = 0;
        gridbag.setConstraints(exitButton, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gridbag.setConstraints(UIPanel, gbc);
        gbc.anchor = GridBagConstraints.EAST;
        gbc.insets.left = 2;
        gbc.insets.right = 2;
        gbc.insets.top = 40;

        Container contentPane = getContentPane();
        contentPane.add(UIPanel, BorderLayout.CENTER);
        contentPane.add(buttonPanel, BorderLayout.SOUTH);

        initialize();

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            SwingUtilities.updateComponentTreeUI(FrameUI.this);
        } catch (Exception ex) {
            System.out.println(ex);
        }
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
}
