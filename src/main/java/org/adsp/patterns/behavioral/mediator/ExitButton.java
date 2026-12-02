package org.adsp.patterns.behavioral.mediator;

import javax.swing.*;

public class ExitButton extends JButton implements CommandInterface {

  public ExitButton(String name) {
    super(name);
  }

  @Override
  public void processEvent() {
    System.exit(0);
  }
}