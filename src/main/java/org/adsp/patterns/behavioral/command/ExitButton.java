package org.adsp.patterns.behavioral.command;

import javax.swing.*;

public class ExitButton extends JButton implements CommandInterface {

    public ExitButton(String name) {
        super(name);
    }

    @Override
    public void processEvent() {
        System.exit(1);
    }
}
