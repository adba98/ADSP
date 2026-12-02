package org.adsp.patterns.behavioral.mediator;

import javax.swing.*;

public class DeleteButton extends JButton implements CommandInterface {
  Mediator mdtr;

  public void processEvent() {
    mdtr.DeleteItem();
  }

  public DeleteButton(String name, Mediator inp_mdtr) {
    super(name);
    mdtr = inp_mdtr;
    mdtr.registerDeleteButton(this);
  }
}
