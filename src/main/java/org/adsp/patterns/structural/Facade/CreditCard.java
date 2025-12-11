package org.adsp.patterns.structural.Facade;

import org.adsp.gui.FrameUI;
import org.adsp.utils.FileUtil;

public class CreditCard {
    String cardType;
    String cardNumber;
    String cardExpDate;

    final String CC_DATA_FILE = "CC.txt";

    public CreditCard(String ccType, String ccNumber, String ccExpDate) {
        cardType = ccType;
        cardNumber = ccNumber;
        cardExpDate = ccExpDate;
    }

    public boolean isValid() {
        if (getCardType().equals(FrameUI.VISA)) {
            return (getCardNumber().trim().length() == 16);
        }
        if (getCardType().equals(FrameUI.DISCOVER)) {
            return (getCardNumber().trim().length() == 15);
        }
        if (getCardType().equals(FrameUI.MASTER)) {
            return (getCardNumber().trim().length() == 16);
        }
        return false;
    }

    public boolean save() {
        FileUtil futil = new FileUtil();
        String dataLine = getCardType() + "," + getCardNumber() + "," + getCardExpDate();
        return futil.writeToFile(CC_DATA_FILE, dataLine, true, true);
    }

    public String getCardType() {
        return cardType;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCardExpDate() {
        return cardExpDate;
    }
}
