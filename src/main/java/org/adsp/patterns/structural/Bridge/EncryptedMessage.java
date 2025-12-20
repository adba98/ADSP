package org.adsp.patterns.structural.Bridge;

public class EncryptedMessage implements Message {
    private final MessageLogger logger;

    public EncryptedMessage(MessageLogger l) {
        logger = l;
    }

    @Override
    public void log(String msg) {
        String str = preProcess(msg);
        logger.logMsg(str);
    }

    private String preProcess(String msg) {
        msg = msg.substring(msg.length() - 1) + msg.substring(0, msg.length() - 1);
        return msg;
    }
}
