package org.adsp.patterns.behavioral.memento;

import org.adsp.utils.FileUtil;

import java.io.*;
import java.util.*;

public class MementoHandler {
  public static final String ID_FILE = "src/main/resources/ID.txt";

  private DataConverter.Memento objMemento = null;

  public DataConverter.Memento getMemento() {
    ObjectInputStream objStream;
    FileUtil util = new FileUtil();

    if (util.isFileExists(ID_FILE)) {
      try {
        objStream = new ObjectInputStream(new FileInputStream(ID_FILE));
        objMemento = (DataConverter.Memento) objStream.readObject();
        objStream.close();
      } catch (Exception e) {
        System.out.println("Error Reading Memento");
        System.exit(1);
      }
      util.deleteFile(ID_FILE);
    }
    return objMemento;
  }

  public void setMemento(DataConverter.Memento memento) {
    ObjectOutputStream objStream;
    try {
      objStream = new ObjectOutputStream(new FileOutputStream(ID_FILE));
      objStream.writeObject(memento);
      objStream.close();
    } catch (Exception e) {
      System.out.println("Error Writing Memento");
      System.exit(1);
    }
  }
}