package org.adsp.patterns.behavioral.mediator;

import javax.swing.*;

public class UploadButton extends JButton implements CommandInterface {
  Mediator mdtr;

  public void processEvent() {
    mdtr.UploadItem();
  }

  public UploadButton(String name, Mediator inp_mdtr) {
    super(name);
    mdtr = inp_mdtr;
    mdtr.registerUploadButton(this);
  }
}
