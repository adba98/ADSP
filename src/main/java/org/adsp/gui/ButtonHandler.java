package org.adsp.gui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ButtonHandler implements ActionListener {
    private final JList<String> localList;
    private final JList<String> remoteList;

    ButtonHandler(JList<String> localList, JList<String> remoteList) {
        this.localList = localList;
        this.remoteList = remoteList;
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals(FrameUI.EXIT)) {
            System.exit(1);
        }
        if (e.getActionCommand().equals(FrameUI.UPLOAD)) {
            int index = localList.getSelectedIndex();
            String selectedItem = localList.getSelectedValue();
            ((DefaultListModel<String>) localList.getModel()).remove(index);
            ((DefaultListModel) remoteList.getModel()).addElement(selectedItem);
        }
        if (e.getActionCommand().equals(FrameUI.DOWNLOAD)) {
            int index = remoteList.getSelectedIndex();
            String selectedItem = remoteList.getSelectedValue();
            ((DefaultListModel<String>) remoteList.getModel()).remove(index);
            ((DefaultListModel) localList.getModel()).addElement(selectedItem);
        }
        if (e.getActionCommand().equals(FrameUI.DELETE)) {
            int index = localList.getSelectedIndex();
            if (index >= 0) {
                ((DefaultListModel<String>) localList.getModel()).remove(index);
            }

            index = remoteList.getSelectedIndex();
            if (index >= 0) {
                ((DefaultListModel<String>) remoteList.getModel()).remove(index);
            }
        }
    }
}
