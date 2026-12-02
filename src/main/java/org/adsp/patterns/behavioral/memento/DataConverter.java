package org.adsp.patterns.behavioral.memento;

import org.adsp.utils.FileUtil;

import java.io.*;
import java.util.*;

public class DataConverter {
  public static final String DATA_FILE = "src/main/resources/Data.txt";
  public static final String OUTPUT_FILE = "src/main/resources/SQL.txt";

  private long ID = 0;

  public Memento createMemento() {
    return (new Memento(ID));
  }

  public void setMemento(Memento memento) {
    if (memento != null) ID = memento.getID();
  }

  public long getLastProcessedID() {
    return ID;
  }

  public boolean process() {
    boolean success = true;
    String inputLine = "";
    long currID = 0;

    try {
      File inFile = new File(DATA_FILE);
      BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(inFile)));
      long lastID = getLastProcessedID();
      while ((inputLine = br.readLine()) != null) {
        StringTokenizer st = new StringTokenizer(inputLine, ",");
        String strID = st.nextToken();
        currID = Long.parseLong(strID);

        if (lastID < currID) {
          Customer c = new Customer(strID, st.nextToken(), st.nextToken(), st.nextToken());

          if (!(c.isValid())) {
            success = false;
            break;
          }
          ID = Long.parseLong(strID);
          FileUtil util = new FileUtil();
          util.writeToFile(OUTPUT_FILE, c.getSQL(), true, true);

        }
      }
      br.close();
    } catch (Exception ex) {
      System.out.println("An error has occurred " + ex.getMessage());
      System.exit(1);
    }
    if (!success) {
      System.out.println("An error has occurred at ID=" + currID);
      System.out.println("Data Record=" + inputLine);
      return false;
    }
    return true;
  }

  public static class Memento implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private final long lastProcessedID;

    private Memento(long id) {
      this.lastProcessedID = id;
    }

    private long getID() {
      return lastProcessedID;
    }
  }
}
