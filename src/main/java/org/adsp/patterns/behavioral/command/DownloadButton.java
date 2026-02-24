package org.adsp.patterns.behavioral.command;

import javax.swing.*;

public class DownloadButton extends JButton implements CommandInterface {
    private final JList<String> localList;
    private final JList<String> remoteList;

    public DownloadButton(String name, JList<String> localList, JList<String> remoteList) {
        super(name);
        this.localList = localList;
        this.remoteList = remoteList;
    }

    @Override
    public void processEvent() {
        int index = remoteList.getSelectedIndex();
        String selectedItem = remoteList.getSelectedValue();
        ((DefaultListModel<?>) remoteList.getModel()).remove(index);
        ((DefaultListModel) localList.getModel()).addElement(selectedItem);
    }
}
