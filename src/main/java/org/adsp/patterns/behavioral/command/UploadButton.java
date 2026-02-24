package org.adsp.patterns.behavioral.command;

import javax.swing.*;

public class UploadButton extends JButton implements CommandInterface {
    private final JList<String> localList;
    private final JList<String> remoteList;

    public UploadButton(String name, JList<String> localList, JList<String> remoteList) {
        super(name);
        this.localList = localList;
        this.remoteList = remoteList;
    }

    @Override
    public void processEvent() {
        int index = localList.getSelectedIndex();
        String selectedItem = localList.getSelectedValue();
        ((DefaultListModel<?>) localList.getModel()).remove(index);
        ((DefaultListModel) remoteList.getModel()).addElement(selectedItem);
    }
}
