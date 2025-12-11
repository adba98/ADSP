package org.adsp.patterns.structural.Facade;

import org.adsp.utils.FileUtil;

public class Account {
    String firstName;
    String lastName;
    final String ACCOUNT_DATA_FILE = "AccountData.txt";

    public Account(String fname, String lname) {
        firstName = fname;
        lastName = lname;
    }

    public boolean isValid() {
        return getLastName().trim().length() >= 6;
    }

    public boolean save() {
        FileUtil futil = new FileUtil();
        String dataLine = getLastName() + "," + getFirstName();
        return futil.writeToFile(ACCOUNT_DATA_FILE, dataLine, true, true);
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}
