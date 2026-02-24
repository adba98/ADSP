package org.adsp.gui;

import org.adsp.patterns.behavioral.command.CommandInterface;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ButtonHandler implements ActionListener {
    public void actionPerformed(ActionEvent e) {
        CommandInterface CommandObj = (CommandInterface) e.getSource();
        CommandObj.processEvent();
    }
}

