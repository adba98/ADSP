package org.adsp.patterns.behavioral.mediator;

import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class ListHandler implements ListSelectionListener {
  public void valueChanged(ListSelectionEvent e) {
    CommandInterface CommandObj =
      (CommandInterface) e.getSource();
    CommandObj.processEvent();
  }
}