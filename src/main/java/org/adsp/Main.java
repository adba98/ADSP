package org.adsp;

import org.adsp.patterns.behavioral.memento.DataConverter;
import org.adsp.patterns.behavioral.memento.MementoHandler;

import javax.swing.*;
import java.awt.*;

public class Main {

  public static void main(String[] args) {
    MementoHandler mementoHandler = new MementoHandler();
    DataConverter converter = new DataConverter();
    converter.setMemento(mementoHandler.getMemento());
    if (!converter.process()) {
      mementoHandler.setMemento(converter.createMemento());
    }
  }
}
