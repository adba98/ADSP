package org.adsp.patterns.behavioral.command;

import javax.swing.*;

public class DeleteButton extends JButton implements CommandInterface {
    private final JList<String> localList;
    private final JList<String> remoteList;

    public DeleteButton(String name, JList<String> localList, JList<String> remoteList) {
        super(name);
        this.localList = localList;
        this.remoteList = remoteList;
    }

    @Override
    public void processEvent() {
        int index = localList.getSelectedIndex();
        if (index >= 0) {
            ((DefaultListModel<?>) localList.getModel()).remove(index);
        }

        index = remoteList.getSelectedIndex();
        if (index >= 0) {
            ((DefaultListModel<?>) remoteList.getModel()).remove(index);
        }
    }
}
