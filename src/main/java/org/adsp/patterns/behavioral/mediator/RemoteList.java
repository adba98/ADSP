package org.adsp.patterns.behavioral.mediator;

import javax.swing.*;

public class RemoteList extends JList implements CommandInterface {
  Mediator mdtr;

  public void processEvent() {
    mdtr.RemoteListSelect();
  }

  public RemoteList(DefaultListModel defObj, Mediator inp_mdtr) {
    super(defObj);
    mdtr = inp_mdtr;
    mdtr.registerRemoteList(this);
  }
}