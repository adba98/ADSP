package org.adsp.patterns.behavioral.mediator;

import javax.swing.*;

public class DownloadButton extends JButton implements CommandInterface {
  Mediator mdtr;

  public void processEvent() {
    mdtr.DownloadItem();
  }

  public DownloadButton(String name, Mediator inp_mdtr) {
    super(name);
    mdtr = inp_mdtr;
    mdtr.registerDownloadButton(this);
  }
}
