package org.adsp.utils;

import java.io.*;
import java.util.Vector;

public class FileUtil {
  DataOutputStream dos;

  public boolean writeToFile(String fileName, String dataLine, boolean isAppendMode, boolean isNewLine) {
    if (isNewLine) {
      dataLine = "\n" + dataLine;
    }
    try {
      File outFile = new File(fileName);
      if (isAppendMode) {
        dos = new DataOutputStream(new FileOutputStream(fileName, true));
      } else {
        dos = new DataOutputStream(new FileOutputStream(outFile));
      }
      dos.writeBytes(dataLine);
      dos.close();
    } catch (FileNotFoundException ex) {
      return (false);
    } catch (IOException ex) {
      return (false);
    }
    return (true);
  }

  public Vector<String> fileToVector(String fileName) {
    Vector<String> v = new Vector<>();
    String inputLine;
    try {
      File inFile = new File(fileName);
      BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(inFile)));
      while ((inputLine = br.readLine()) != null) {
        v.addElement(inputLine.trim());
      }
      br.close();
    } catch (IOException ignored) {
    }
    return (v);
  }

  public boolean isFileExists(String fileName) {
    File file = new File(fileName);
    return file.exists();
  }


  public boolean deleteFile(String fileName) {
    File file = new File(fileName);
    return file.delete();
  }

}
