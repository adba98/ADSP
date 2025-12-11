package org.adsp.patterns.structural.Facade;

import org.adsp.utils.FileUtil;

public class Address {
    String address;
    String city;
    String state;

    final String ADDRESS_DATA_FILE = "Address.txt";

    public Address(String add, String cty, String st) {
        address = add;
        city = cty;
        state = st;
    }

    public boolean isValid() {
        return getState().trim().length() >= 2;
    }

    public boolean save() {
        FileUtil futil = new FileUtil();
        String dataLine = getAddress() + "," + getCity() + "," + getState();
        return futil.writeToFile(ADDRESS_DATA_FILE, dataLine, true, true);
    }

    public String getAddress() {
        return address;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }
}
