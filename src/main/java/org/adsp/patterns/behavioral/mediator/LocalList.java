package org.adsp.patterns.behavioral.mediator;

import javax.swing.*;

public class LocalList extends JList implements CommandInterface {
  Mediator mdtr;

  public void processEvent() {
    mdtr.LocalListSelect();
  }

  public LocalList(DefaultListModel defObj, Mediator inp_mdtr) {
    super(defObj);
    mdtr = inp_mdtr;
    mdtr.registerLocalList(this);
  }
}