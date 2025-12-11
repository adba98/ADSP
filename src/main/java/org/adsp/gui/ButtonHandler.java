package org.adsp.gui;

import org.adsp.patterns.structural.Facade.CustomerFacade;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ButtonHandler implements ActionListener {
    FrameUI frame;

    public ButtonHandler(FrameUI frame) {
        this.frame = frame;
    }

    public void actionPerformed(ActionEvent e) {
        String validateCheckResult;

        if (e.getActionCommand().equals(FrameUI.EXIT)) {
            System.exit(1);
        }
        if (e.getActionCommand().equals(FrameUI.VALIDATE_SAVE)) {
            CustomerFacade facade = getCustomerFacade();
            boolean result = facade.saveCustomerData();
            if (result) {
                validateCheckResult = " Valid Customer Data: Data Saved Successfully ";
            } else {
                validateCheckResult = " Invalid Customer Data: Data Could Not Be Saved ";
            }
            frame.setResultDisplay(validateCheckResult);
        }
    }

    private CustomerFacade getCustomerFacade() {
        String firstName = frame.getFirstName();
        String lastName = frame.getLastName();
        String address = frame.getAddress();
        String city = frame.getCity();
        String state = frame.getAddrState();
        String cardType = frame.getCardType();
        String cardNumber = frame.getCardNumber();
        String cardExpDate = frame.getExpDate();

        CustomerFacade facade = new CustomerFacade();
        facade.setFName(firstName);
        facade.setLName(lastName);
        facade.setAddress(address);
        facade.setCity(city);
        facade.setState(state);
        facade.setCardType(cardType);
        facade.setCardNumber(cardNumber);
        facade.setCardExpDate(cardExpDate);
        return facade;
    }
}
