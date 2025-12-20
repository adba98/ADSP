package org.adsp.patterns.structural.Bridge;

public class TextMessage implements Message {
    private final MessageLogger logger;

    public TextMessage(MessageLogger l) {
        logger = l;
    }

    @Override
    public void log(String msg) {
        String str = preProcess(msg);
        logger.logMsg(str);
    }

    private String preProcess(String msg) {
        return msg;
    }
}
