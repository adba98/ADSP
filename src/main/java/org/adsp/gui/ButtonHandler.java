package org.adsp.gui;

import org.adsp.patterns.structural.Adapter.Customer;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ButtonHandler implements ActionListener {
    FrameUI frame;

    public ButtonHandler(FrameUI frame) {
        this.frame = frame;
    }

    public void actionPerformed(ActionEvent e) {
        String validationResult;

        if (e.getActionCommand().equals(FrameUI.EXIT)) {
            System.exit(1);
        }
        if (e.getActionCommand().equals(FrameUI.VALIDATE)) {
            String custName = frame.getCustomerName();
            String address = frame.getAddress();
            String zip = frame.getZip();
            String state = frame.getAddrState();
            String addressType = frame.getAddressType();

            Customer objCustomer = new Customer(custName, address, zip, state, addressType);

            if (objCustomer.isValidCustomerAddress()) {
                validationResult = "Valid customer data";
            } else {
                validationResult = "Invalid customer data";
            }

            frame.setResultValue(validationResult);
        }
    }
}
